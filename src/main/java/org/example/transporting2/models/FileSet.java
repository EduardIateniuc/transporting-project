package org.example.transporting2.models;

public enum FileSet {
    FDRIVER("drivers.json"),
    FAGENT("agents.txt"),
    FCONTRACT("contracts.txt"),
    FPERSON("persons.txt");
    String workFile;

    FileSet(String workFile) {
        this.workFile = workFile;
    }

    public String getWorkFile() {
        return workFile;
    }

    public void setWorkFile(String workFile) {
        this.workFile = workFile;
    }
}
