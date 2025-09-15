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
public class Course {
    String name;
    int CourseId;

    public Course(String name, int CourseId) {
        this.name = name;
        this.CourseId = CourseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCourseId() {
        return CourseId;
    }

    public void setCourseId(int CourseId) {
        this.CourseId = CourseId;
    }
}
