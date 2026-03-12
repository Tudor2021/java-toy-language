package gui;

import controller.ProgramController;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import model.statement.Statement;
import repository.ProgramRepository;
import model.state.*;
import model.myException.*;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class ProgramChoiceController implements Initializable {

    @FXML
    private ListView<Example> programListView;

    @FXML
    private Button displayButton;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        programListView.setItems(FXCollections.observableArrayList(Examples.getExamples()));
    }

    @FXML
    private void displayProgram(ActionEvent actionEvent) {
        Example selectedExample = programListView.getSelectionModel().getSelectedItem();
        if (selectedExample == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error encountered");
            alert.setContentText("No program selected!");
            alert.showAndWait();
            return;
        }

        Statement selectedStatement = selectedExample.getStatement();

        int id = programListView.getSelectionModel().getSelectedIndex() + 1;
        try {
            selectedStatement.typecheck(new MyDictionary<>());
            ProgramState programState = new ProgramState(new StackExecutionStack(), new MapSymbolTable(), new ListOut(),
                    new MapFileTable(), new MapHeap());
            programState.executionStack().push(selectedStatement);
            ProgramRepository repository = new ProgramRepository("log" + id + ".txt");
            repository.setPrgList(List.of(programState));
            ProgramController controller = new ProgramController(repository);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("resources/MainWindow.fxml"));
            Parent root = loader.load();
            MainWindowController mainWindowController = loader.getController();
            mainWindowController.setController(controller);

            Stage stage = new Stage();
            stage.setTitle("Program Execution");
            stage.setScene(new Scene(root, 800, 600));
            stage.show();
        } catch (MyException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Typecheck Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
