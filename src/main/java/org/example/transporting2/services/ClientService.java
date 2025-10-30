package org.example.transporting2.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.example.transporting2.models.Client;
import org.example.transporting2.models.Driver;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ClientService implements ICompanyElement<Client>, Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Client> clients = new ArrayList<>();
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public ClientService() {
        clients = new ArrayList<>();
    }

    @Override
    public List<Driver> readInfo(String fileName){
        try {
            clients = objectMapper.readValue(new File(fileName),
                    TypeFactory.defaultInstance().constructCollectionType(ArrayList.class, Client.class));
        } catch (IOException e) {
            System.out.println("Error reading file " + fileName + ": " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void showInfo(){
        System.out.println("Clients:");
        for (Client client : clients) {
            System.out.println(clients);
        }
    }

    @Override
    public void addInfo(Client client) {
        clients.add(client);
        System.out.println("clients added: " + clients.size());
    }



    @Override
    public void editInfo(Client client) {
        for (Client c : clients) {
            if (c.getId() == client.getId()) {
                c.setName(client.getName());
                c.setAddress(client.getAddress());
                c.setPhoneNumber(client.getPhoneNumber());
                c.setIdnp(client.getIdnp());
                c.setCompanyName(client.getCompanyName());
                c.setEmail(client.getEmail());

                System.out.println("Driver edited: " + c.getId());
            }
        }
    }

    @Override
    public void deleteInfo(Client client) {
        clients.remove(client);
    }

    @Override
    public void saveInfo(String fileName) {
        try {
            objectMapper.writeValue(new File(fileName), clients);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Client findClientById(Integer id, ArrayList<Client> clients) {
        for (Client client : clients) {
            if (client.getId() == id) {
                return client;
            }
        }
        return null;
    }

    public ArrayList<Client> getClients() {
        return clients;
    }

    public void setClients(ArrayList<Client> clients) {
        this.clients = clients;
    }
}
