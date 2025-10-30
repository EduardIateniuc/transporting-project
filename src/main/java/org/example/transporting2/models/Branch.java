package org.example.transporting2.models;

public class Branch {
    private int id;
    private String branchName;
    private String city;
    private String address;
    private String phoneNumber;
    private String typeOfProduct;

    public Branch() {
    }

    public Branch(int id, String branchName, String city, String address, String phoneNumber, String typeOfProduct) {
        this.id = id;
        this.branchName = branchName;
        this.city = city;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.typeOfProduct = typeOfProduct;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getTypeOfProduct() {
        return typeOfProduct;
    }

    public void setTypeOfProduct(String typeOfProduct) {
        this.typeOfProduct = typeOfProduct;
    }

    @Override
    public String toString() {
        return "Branch{" +
                "id=" + id +
                ", branchName='" + branchName + '\'' +
                ", city='" + city + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", typeOfProduct='" + typeOfProduct + '\'' +
                '}';
    }
}
