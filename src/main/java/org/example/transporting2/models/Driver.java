package org.example.transporting2.models;

import java.io.Serializable;

public class Driver extends Person implements Serializable {
    private static final long serialVersionUID = 1L;


    private int stage;
    private String category;
    private int salary;


    public Driver() {
    }

    public Driver(int stage, String category, int salary) {
        this.stage = stage;
        this.category = category;
        this.salary = salary;
    }

    public Driver(int id,
                  String name,
                  String address,
                  String phoneNumber,
                  String idnp,
                  int stage,
                  String category,
                  int salary) {
        super(name, address, phoneNumber, idnp, id);
        this.stage = stage;
        this.category = category;
        this.salary = salary;
    }



    public int getStage() {
        return stage;
    }

    public void setStage(int stage) {
        this.stage = stage;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }


    @Override
    public String toString() {
        return "Driver{" +
                "stage=" + stage + "\'" +
                ", category='" + category + '\'' +
                ", salary=" + salary +
                '}';
    }
}
