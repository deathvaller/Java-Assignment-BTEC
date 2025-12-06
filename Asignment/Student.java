/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Asignment;

/**
 *
 * @author ngoc minh
 */
public class Student{
    private String id;
    private String name;
    private double marks;

    public Student(String id, String name, double marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String getId() {return id;}
    public String getName() {return name;}
    public double getMarks() {return marks;}

    public void setName(String name) {this.name = name;}
    public void setMarks(double marks) {this.marks = marks;}

    public String getRank() {
        if (marks < 5) return "Fail";
        if (marks < 6.5) return "Medium";
        if (marks < 7.5) return "Good";
        if (marks < 9) return "Very good";
        return "Excellent";
    }

    public void display() {
        System.out.printf("%-10s %-20s %-10.2f %-12s\n",
                id, name, marks, getRank());
    }
}