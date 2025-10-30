package org.example.transporting2.models;

public class Client extends Person{
    private String companyName;
    private String email;

    public Client() {
    }

    public Client(int id,
                  String name,
                  String address,
                  String phoneNumber,
                  String idnp,
                  String companyName, String email) {
        super(name, address, phoneNumber, idnp, id);
        this.companyName = companyName;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Client{" +
                "companyName='" + companyName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
