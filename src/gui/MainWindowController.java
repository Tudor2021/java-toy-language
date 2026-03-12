package gui;

import controller.ProgramController;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.state.ProgramState;
import model.value.Value;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class MainWindowController implements Initializable {

    private ProgramState lastSelectedState = null;
    @FXML
    private TextField numberOfPrgStatesTextField;

    @FXML
    private TableView<Map.Entry<Integer, Value>> heapTableView;

    @FXML
    private TableColumn<Map.Entry<Integer, Value>, Integer> addressColumn;

    @FXML
    private TableColumn<Map.Entry<Integer, Value>, String> valueColumn;

    @FXML
    private ListView<String> outputListView;

    @FXML
    private ListView<String> fileTableListView;

    @FXML
    private ListView<Integer> prgStateIdentifiersListView;

    @FXML
    private TableView<Map.Entry<String, Value>> symbolTableView;

    @FXML
    private TableColumn<Map.Entry<String, Value>, String> variableNameColumn;

    @FXML
    private TableColumn<Map.Entry<String, Value>, String> variableValueColumn;

    @FXML
    private ListView<String> executionStackListView;

    @FXML
    private Button runOneStepButton;

    private ProgramController controller;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        addressColumn.setCellValueFactory(p -> new SimpleIntegerProperty(p.getValue().getKey()).asObject());
        valueColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getValue().toString()));
        variableNameColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getKey()));
        variableValueColumn.setCellValueFactory(p -> new SimpleStringProperty(p.getValue().getValue().toString()));
    }

    public void setController(ProgramController controller) {
        this.controller = controller;
        populate();
    }

    private ProgramState getCurrentProgramState() {
        if (controller.getRepository().getPrgList().isEmpty())
            return null;
        int currentId = prgStateIdentifiersListView.getSelectionModel().getSelectedIndex();
        if (currentId == -1)
            return controller.getRepository().getPrgList().get(0);
        return controller.getRepository().getPrgList().get(currentId);
    }

    private void populate() {
        // If there are active threads, update our reference to the first one
        if (!controller.getRepository().getPrgList().isEmpty()) {
            lastSelectedState = controller.getRepository().getPrgList().get(0);
        }

        populateHeap();
        populateProgramStateIdentifiers();
        populateFileTable();
        populateOutput();
        populateSymbolTable();
        populateExecutionStack();

        numberOfPrgStatesTextField.setText(String.valueOf(controller.getRepository().getPrgList().size()));
    }

    private void populateHeap() {
        ProgramState state = controller.getRepository().getPrgList().isEmpty() ?
                lastSelectedState : controller.getRepository().getPrgList().get(0);

        if (state == null) return;

        heapTableView.setItems(FXCollections.observableArrayList(state.heap().getContent().entrySet()));
        heapTableView.refresh();
    }

    private void populateProgramStateIdentifiers() {
        List<ProgramState> programStates = controller.getRepository().getPrgList();
        prgStateIdentifiersListView.setItems(FXCollections.observableArrayList(controller.getRepository().getPrgList()
                .stream().map(ProgramState::getId).collect(Collectors.toList())));
        prgStateIdentifiersListView.refresh();
    }

    private void populateFileTable() {
        ProgramState state = controller.getRepository().getPrgList().isEmpty() ?
                lastSelectedState : controller.getRepository().getPrgList().get(0);

        if (state == null) return;

        fileTableListView.setItems(FXCollections.observableArrayList(state.fileTable().getContent().keySet()
                .stream().map(Object::toString).collect(Collectors.toList())));
        fileTableListView.refresh();
    }

    private void populateOutput() {
        // Check if we have any state (current or previous) to read the Out list from
        ProgramState state = controller.getRepository().getPrgList().isEmpty() ?
                lastSelectedState : controller.getRepository().getPrgList().get(0);

        if (state == null) return;

        outputListView.setItems(FXCollections.observableArrayList(
                state.out().getContent().stream().map(Object::toString).collect(Collectors.toList())));
        outputListView.refresh();
    }

    private void populateSymbolTable() {
        ProgramState programState = getCurrentProgramState();
        List<Map.Entry<String, Value>> symbolTableList = new ArrayList<>();
        if (programState != null)
            symbolTableList = new ArrayList<>(programState.symbolTable().getContent().entrySet());
        symbolTableView.setItems(FXCollections.observableArrayList(symbolTableList));
        symbolTableView.refresh();
    }

    private void populateExecutionStack() {
        ProgramState programState = getCurrentProgramState();
        List<String> executionStackList = new ArrayList<>();
        if (programState != null)
            executionStackList = programState.executionStack().getContent().stream().map(Object::toString)
                    .collect(Collectors.toList());
        executionStackListView.setItems(FXCollections.observableArrayList(executionStackList));
        executionStackListView.refresh();
    }

    @FXML
    public void changeProgramState(MouseEvent event) {
        populateSymbolTable();
        populateExecutionStack();
    }

    @FXML
    public void runOneStep(ActionEvent actionEvent) {
        if (controller != null) {
            try {
                List<ProgramState> programStates = controller.getRepository().getPrgList();
                if (programStates.isEmpty()) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Program finished!");
                    alert.showAndWait();
                    return;
                }
                controller.executeOneStep();
                populate();
            } catch (InterruptedException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Execution Error");
                alert.setHeaderText(null);
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        }
    }
}
