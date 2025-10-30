package org.example.transporting2.models;

public class Person {
    private String name;
    private String address;
    private String phoneNumber;
    private String idnp;
    public int id;

    public Person() {
    }

    public Person(String name, String address, String phoneNumber, String idnp, Integer id) {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.idnp = idnp;
        this.id = id;
    }

    public String getIdnp() {
        return idnp;
    }

    public void setIdnp(String idnp) {
        this.idnp = idnp;
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", idnp='" + idnp + '\'' +
                '}';
    }
}
