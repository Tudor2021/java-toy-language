package model.state;

import model.myException.ADTException;
import model.type.Type;
import model.value.Value;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class MapSymbolTable implements SymbolTable {

    private final Map<String, Value> map = new HashMap<>();

    @Override
    public boolean isDefined(String variableName) {
        return map.containsKey(variableName);
    }

    @Override
    public Type getType(String variableName) {
        return map.get(variableName).getType();
    }

    @Override
    public void declareVariable(String variableName, Type type) {
        map.put(variableName, type.getDefaultValue());
    }

    @Override
    public void update(String variableName, Value value) {
        map.put(variableName, value);
    }

    @Override
    public Map<String, Value> getContent() {
        return map;
    }

    @Override
    public Value getValue(String variableName) {
        if (!isDefined(variableName)) {
            throw new ADTException("Variable " + variableName + " is not defined.");
        }
        return map.get(variableName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");

        for (var entry : map.entrySet()) {
            sb.append(entry.getKey())
                    .append("->")
                    .append(entry.getValue())
                    .append(", ");
        }

        if (sb.length() > 1) {
            sb.setLength(sb.length() - 2);
        }

        sb.append("}");
        return sb.toString();
    }

    @Override
    public Collection<Value> getValues() {
        return map.values();
    }

    @Override
    public SymbolTable clone() {
        MapSymbolTable copy = new MapSymbolTable();
        for (var entry : map.entrySet()) {
            copy.declareVariable(entry.getKey(), entry.getValue().getType());
            copy.update(entry.getKey(), entry.getValue());
        }
        return copy;
    }

}
