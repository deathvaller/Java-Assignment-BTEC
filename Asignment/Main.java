/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Asignment;
import java.util.Scanner;
/**
 *
 * @author ngoc minh
 */
public class Main{
     public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();
        int choice = 0;

        do{
            System.out.println("STUDENT MANAGEMENT");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student by ID (Binary Search)");
            System.out.println("5. Search Student by Name (Linear Search)");
            System.out.println("6. Sort Students by Marks (QuickSort)");
            System.out.println("7. Display All Students");
            System.out.println("0. Exit");
            boolean validInput = false;
        while (!validInput){ 
            System.out.print("Choose number: ");
            try{
                choice = sc.nextInt();
                sc.nextLine(); 
                validInput = true; 
            } catch (Exception e){
                System.out.println("You must enter a number!");
                sc.nextLine(); 
            }
        }
            switch (choice){
                case 1 -> sm.addStudent();
                case 2 -> sm.editStudent();
                case 3 -> sm.deleteStudent();
                case 4 -> sm.searchStudent();
                case 5 -> sm.searchStudentByName();
                case 6 -> sm.quickSortByMarks();
                case 7 -> sm.displayAll();
                case 0 -> System.out.println("Bye!");
                default -> System.out.println("Invalid!");
            }
        } while (choice != 0);
    }
}