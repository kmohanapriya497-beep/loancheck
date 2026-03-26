package app;

import service.*;
import entity.*;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerService cs = new CustomerService();
        LoanService ls = new LoanService();

        while (true) {

            System.out.println("\n1.Add Customer\n2.View Customers\n3.Apply Loan\n4.View Loans\n5.Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();

                    System.out.print("Credit Score: ");
                    int cscr = sc.nextInt();

                    cs.add(new Customer(name, age, salary, cscr));
                    break;

                case 2:
                    cs.view();
                    break;

                case 3:
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();

                    System.out.print("Age: ");
                    int a = sc.nextInt();

                    System.out.print("Salary: ");
                    double s = sc.nextDouble();

                    System.out.print("Credit Score: ");
                    int cscore = sc.nextInt();

                    System.out.print("Loan Amount: ");
                    double amt = sc.nextDouble();

                    ls.applyLoan(cid, a, s, cscore, amt);
                    break;

                case 4:
                    ls.view();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}