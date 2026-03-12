package model.state;

import java.io.BufferedReader;

public interface FileTable {
    boolean isOpen(String filename);

    void addOpenFile(String filename, BufferedReader bufferedReader);

    BufferedReader getOpenFile(String filename);

    void closeFile(String filename);

    java.util.Map<String, BufferedReader> getContent();
}
