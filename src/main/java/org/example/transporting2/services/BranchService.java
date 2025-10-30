package org.example.transporting2.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.example.transporting2.models.Branch;
import org.example.transporting2.models.Driver;


import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BranchService implements ICompanyElement<Branch>, Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Branch> branches;
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public BranchService() {
        branches = new ArrayList<>();
    }

    public BranchService(ArrayList<Branch> branches) {
        this.branches = branches;
    }

    @Override
    public List<Driver> readInfo(String fileName) {
        try {
            branches = objectMapper.readValue(new File(fileName),
                    TypeFactory.defaultInstance().constructCollectionType(ArrayList.class, Branch.class));
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void showInfo() {
        System.out.println("Branches");
        for (Branch branch : branches) {
            System.out.println(branch);
        }
    }

    @Override
    public void addInfo(Branch branch) {
        branches.add(branch);
        System.out.println("Branch added: " + branches.size());
    }





    @Override
    public void editInfo(Branch branch) {
        for (Branch d : branches) {
            if (d.getId() == branch.getId()) {
                d.setBranchName(branch.getBranchName());
                d.setCity(branch.getCity());
                d.setAddress(branch.getAddress());
                d.setPhoneNumber(branch.getPhoneNumber());
                d.setTypeOfProduct(branch.getTypeOfProduct());
                System.out.println("Branch edited: " + d.getId());
            }
        }
    }

    @Override
    public void deleteInfo(Branch branch) {
        branches.remove(branch);
    }

    @Override
    public void saveInfo(String fileName) {
        try {
            objectMapper.writeValue(new File(fileName), branches);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Branch findBranchById(Integer id, ArrayList<Branch> branches) {
        for (Branch branch : branches) {
            if (branch.getId() == id) {
                return branch;
            }
        }
        return null;
    }

    public ArrayList<Branch> getBranches() throws IOException {
        // Возвращает список всех отделений
        List<Branch> branches = new ArrayList<>();
        // Пример добавления данных
        branches = objectMapper.readValue(new File("branches.json"),
                TypeFactory.defaultInstance().constructCollectionType(ArrayList.class, Branch.class));
        return (ArrayList<Branch>) branches;
    }

    public void setBranches(ArrayList<Branch> branches) {
        this.branches = branches;
    }
}
