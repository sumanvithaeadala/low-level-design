package org.sumanvitha.uml;

import java.util.List;

class Professor {
    private String name;

    public Professor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Department {
    private String name;
    private List<Professor> professors;

    // Dept "has-a" professors, but professors can exist without the department (aggregation)
    public Department(String name, List<Professor> professors) {
        this.name = name;
        this.professors = professors;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setProfessors(List<Professor> professors) {
        this.professors = professors;
    }

    public void getProfessorsInDept() {
        System.out.println("Professors in " + name + " department:");
        for (Professor professor : professors) {
            System.out.println(professor.getName());
        }
    }


}
public class AggregationExample {

        public static void main(String[] args) {
            Professor prof1 = new Professor("Dr. Smith");
            Professor prof2 = new Professor("Dr. Johnson");

            Department csDept = new Department("Computer Science", List.of(prof1, prof2));
            csDept.getProfessorsInDept();


            System.out.println("Professor 1: " + prof1.getName());
            System.out.println("Professor 2: " + prof2.getName());
        }
}
