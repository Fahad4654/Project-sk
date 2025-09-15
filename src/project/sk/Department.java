/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project.sk;

/**
 *
 * @author HP
 */
public class Department {
    String name;
    String HeadName;
    String[] courses;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHeadName() {
        return HeadName;
    }

    public void setHeadName(String HeadName) {
        this.HeadName = HeadName;
    }

    public String[] getCourses() {
        return courses;
    }

    public void setCourses(String[] courses) {
        this.courses = courses;
    }

    public Department(String name, String HeadName, String[] courses) {
        this.name = name;
        this.HeadName = HeadName;
        this.courses = courses;
    }
    
}
