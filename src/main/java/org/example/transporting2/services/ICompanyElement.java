package org.example.transporting2.services;

import org.example.transporting2.models.Driver;

import java.text.ParseException;
import java.util.List;

public interface ICompanyElement<T> {
    public List<Driver> readInfo(String fileName);
    public void showInfo();
    public void addInfo(T object) throws ParseException;


    public void editInfo(T object) throws ParseException;
    public void deleteInfo(T object);
    public void saveInfo(String fileName);

}
