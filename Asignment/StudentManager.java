/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Asignment;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author ngoc minh
 */
public class StudentManager{
    private ArrayList<Student> list = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent(){
        int id = 0;
        String name = "";
        double marks = 0.0;

        while (true){
            System.out.print("Enter ID: ");
            try{
                id = Integer.parseInt(sc.nextLine());
                if (id <= 0){
                    System.out.println("ID must be a positive integer!");
                } 
                else{
                    break;
                }
            } 
            catch (NumberFormatException e){
                System.out.println("ID must be an integer!");
            }
        }

        while (true){
            System.out.print("Full name: ");
            name = sc.nextLine();
            if (name.matches("[a-zA-Z ]+")){
                break;
            } 
            else{
                System.out.println("Name can only contain letters!");
            }
        }

        while (true){
            System.out.print("Marks: ");
            try{
                marks = Double.parseDouble(sc.nextLine());
                if (marks < 0 || marks > 10){
                    System.out.println("Marks must be between 0 and 10!");
                } 
                else{
                    break;
                }
            } 
            catch (NumberFormatException e){
                System.out.println("Marks must be numbers!");
            }
        }

        list.add(new Student(String.valueOf(id), name, marks));
        System.out.println("Added successfully!");
    }
    public void editStudent(){
        System.out.print("Enter ID to edit: ");
        String id = sc.nextLine();
        int pos = binarySearchByID(id);
        if (pos == -1){
            System.out.println("Not found!");
            return;
        }

        String newName = "";
        while (true){
            System.out.print("New name: ");
            newName = sc.nextLine();
            if (newName.matches("[a-zA-Z ]+")){
                break;
            } 
            else{
                System.out.println("Name can only contain letters!");
            }
        }
        list.get(pos).setName(newName);

        double newMarks = 0.0;
        while (true){
            System.out.print("New marks: ");
            try{
                newMarks = Double.parseDouble(sc.nextLine());
                if (newMarks < 0 || newMarks > 10){
                    System.out.println("Marks must be between 0 and 10!");
                } 
                else{
                    break;
                }
            } 
            catch (NumberFormatException e){
                System.out.println("Marks must be numbers!");
            }
        }
        list.get(pos).setMarks(newMarks);

        System.out.println("Update complete!");
    }

    public void deleteStudent(){
        System.out.print("Enter ID to delete: ");
        String id = sc.nextLine();

        int pos = binarySearchByID(id);
        if (pos == -1){
            System.out.println(" Not found!");
            return;
        }

        list.remove(pos);
        System.out.println(" Deleted!");
    }

    public void displayAll(){
        if (list.isEmpty()){
            System.out.println("No deta!");
            return;
        }

        System.out.printf("\n%-10s %-20s %-10s %-12s\n",
                "ID", "Name", "Marks", "Rank");
        System.out.println("----------------------------------------------");

        for (Student s : list) s.display();
    }

    public void quickSortByMarks(){
        quickSortMarks(0, list.size() - 1);
        System.out.println(" Sorted by marks (QuickSort)");
    }

    private void quickSortMarks(int low, int high){
        if (low < high){
            int pi = partitionMarks(low, high);
            quickSortMarks(low, pi - 1);
            quickSortMarks(pi + 1, high);
        }
    }

    private int partitionMarks(int low, int high){
        double pivot = list.get(high).getMarks();
        int i = low - 1;

        for (int j = low; j < high; j++){
            if (list.get(j).getMarks() <= pivot){
                i++;
                swap(i, j);
            }
        }
        swap(i + 1, high);
        return i + 1;
    }

    private void quickSortByID(){
        quickSortID(0, list.size() - 1);
    }

    private void quickSortID(int low, int high){
        if (low < high){
            int pi = partitionID(low, high);
            quickSortID(low, pi - 1);
            quickSortID(pi + 1, high);
        }
    }
    private int partitionID(int low, int high){
        String pivot = list.get(high).getId();
        int i = low - 1;

        for (int j = low; j < high; j++){
            if (list.get(j).getId().compareTo(pivot) <= 0){
                i++;
                swap(i, j);
            }
        }

        swap(i + 1, high);
        return i + 1;
    }

    public int binarySearchByID(String id){
        quickSortByID();

        int left = 0, right = list.size() - 1;

        while (left <= right){
            int mid = (left + right) / 2;
            int cmp = id.compareTo(list.get(mid).getId());

            if (cmp == 0) return mid;
            else if (cmp < 0) right = mid - 1;
            else left = mid + 1;
        }
        return -1;
    }

    //  UTILS 
    private void swap(int i, int j){
        Student temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    public void searchStudent(){
        String id = "";
        while (true) {
            System.out.print("Enter ID to search: ");
            id = sc.nextLine();

            if (id.matches("\\d+")) {
                break;
            } 
            else {
                System.out.println("ID must be numbers!");
            }
        }

        int pos = binarySearchByID(id);
        if (pos == -1){
            System.out.println(" Not found!");
            return;
    }

    System.out.printf("\n%-10s %-20s %-10s %-12s\n",
            "ID", "Name", "Marks", "Rank");
    list.get(pos).display();
    }
    public ArrayList<Student> linearSearchByName(String name){
        ArrayList<Student> result = new ArrayList<>();

        for (Student s : list) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }

        return result;
    }
    public void searchStudentByName(){
        String name = "";
        while (true){
            System.out.print("Enter name to search: ");
            name = sc.nextLine();

            if (name.matches("[a-zA-Z ]+")) {
                break;
            } 
            else{
                System.out.println("Name can only contain letters!");
            }
        }

        ArrayList<Student> found = linearSearchByName(name);

        if (found.isEmpty()){
            System.out.println(" Not found!");
            return;
        }

        System.out.printf("\n%-10s %-20s %-10s %-12s\n",
                "ID", "Name", "Marks", "Rank");
        System.out.println("----------------------------------------------");

        for (Student s : found){
            s.display();
        }
    }
}