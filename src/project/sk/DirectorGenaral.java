/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;


/**
 *
 * @author HP
 */
public class DirectorGenaral implements Serializable{
    String name;
    int id;
    String gender;
    LocalDate DOB;
    int age;
    String password;

    public DirectorGenaral(String name, int id, String gender, LocalDate DOB, int age, String password) {
        this.name = name;
        this.id = id;
        this.gender = gender;
        this.DOB = DOB;
        this.age = age;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDOB() {
        return DOB;
    }

    public void setDOB(LocalDate DOB) {
        this.DOB = DOB;
    }

    public int getAge() {
        return Period.between(DOB, LocalDate.now()).getYears();
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "DirectorGenaral{" + "name=" + name + ", id=" + id + ", gender=" + gender + ", DOB=" + DOB + ", age=" + age + '}';
    }
}
