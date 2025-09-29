package com.pluralsight;
import java.util.Scanner;

/**
 * Workshop 1: Financial Calculators
 * - Console (CLI) app with a menu
 * - Implements 3 calculators:
 *   1) Mortgage (monthly payment + total interest)
 *   2) CD Future Value (daily compounding)
 *   3) Present Value of an Ordinary Annuity
 */
public class FinancialCalculators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- MENU ---
        System.out.println("Welcome to Financial Calculators");
        System.out.println("Choose a calculator:");
        System.out.println("1) Mortgage Calculator");
        System.out.println("2) CD Future Value Calculator");
        System.out.println("3) Present Value of Annuity");
        System.out.print("Enter 1, 2, or 3: ");
        int choice = scanner.nextInt();

        // --- CALCULATOR 1 ---
        if (choice == 1) {
            System.out.println("\n--- Mortgage Calculator ---");
            System.out.print("Enter loan amount (principal): ");
            double principal = scanner.nextDouble();

            System.out.print("Enter annual interest rate (example 7.5): ");
            double annualRate = scanner.nextDouble();

            System.out.print("Enter loan term in years: ");
            int years = scanner.nextInt();

            double r = annualRate / 100;      // percent to decimal
            double i = r / 12;                // monthly interest
            int n = years * 12;               // number of months

            double monthlyPayment;
            if (i == 0) {
                monthlyPayment = principal / n;
            } else {
                double factor = Math.pow(1 + i, n);
                monthlyPayment = principal * (i * factor) / (factor - 1);
            }

            double totalPaid = monthlyPayment * n;
            double totalInterest = totalPaid - principal;

            System.out.println("Monthly Payment: $" + monthlyPayment);
            System.out.println("Total Interest: $" + totalInterest);
        }

        // --- CALCULATOR 2 ---
        if (choice == 2) {
            System.out.println("\n--- CD Future Value Calculator ---");
            System.out.print("Enter deposit amount: ");
            double deposit = scanner.nextDouble();

            System.out.print("Enter annual interest rate (example 1.75): ");
            double annualRate = scanner.nextDouble();

            System.out.print("Enter number of years: ");
            int years = scanner.nextInt();

            double r = annualRate / 100;
            int days = 365 * years;

            double fv = deposit * Math.pow(1 + r / 365, days);
            double interest = fv - deposit;

            System.out.println("Future Value: $" + fv);
            System.out.println("Total Interest: $" + interest);
        }

        // --- CALCULATOR 3 ---
        if (choice == 3) {
            System.out.println("\n--- Present Value of Annuity ---");
            System.out.print("Enter monthly payout: ");
            double payment = scanner.nextDouble();

            System.out.print("Enter annual interest rate (example 2.5): ");
            double annualRate = scanner.nextDouble();

            System.out.print("Enter number of years: ");
            int years = scanner.nextInt();

            int n = years * 12;
            double r = annualRate / 100;
            double j = r / 12;

            double pv;
            if (r == 0) {
                pv = payment * n;
            } else {
                double factor = Math.pow(1 + j, -n);
                pv = payment * (1 - factor) / j;
            }

            System.out.println("Present Value: $" + pv);
        }

        scanner.close();
    }
}




