package com.company;

import java.util.Scanner;

public class scanner {
    public static void main(String[] args){
        String name;
        int rollno;
        int marks;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name");
        name = sc.nextLine();
        System.out.println("Enter your rollno");
        rollno = sc.nextInt();
        System.out.println("Enter your marks");
        marks = sc.nextInt();

    }
 
    
}
