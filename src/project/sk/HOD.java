/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

import java.io.Serializable;
import java.time.LocalDate;


/**
 *
 * @author HP
 */
public class HOD implements Serializable{
    int id;
    String name;
    String Department;
    LocalDate DOB;
    String address;
    String contact;
    String password;

    public HOD(int id, String name, String Department, LocalDate DOB, String address, String contact, String password) {
        this.id = id;
        this.name = name;
        this.Department = Department;
        this.DOB = DOB;
        this.address = address;
        this.contact = contact;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String Department) {
        this.Department = Department;
    }

    public LocalDate getDOB() {
        return DOB;
    }

    public void setDOB(LocalDate DOB) {
        this.DOB = DOB;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "HOD{" + "id=" + id + ", name=" + name + ", Department=" + Department + ", DOB=" + DOB + ", address=" + address + ", contact=" + contact + '}';
    }

}
