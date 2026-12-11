package com.example.calculator;
import java.util.Scanner;
public class calci {
    public double add(double a,double b){return a+b;}
    public double subtract(double a,double b){return a-b;}
    public double multiply(double a,double b){return a*b;}
    public double divide(double a,double b){
        if(b==0) throw new ArithmeticException("Cannot divide by zero.");
        return a/b;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in); calci c=new calci();
        System.out.println("===== SIMPLE CALCULATOR =====");
        System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division");
        try {
            System.out.print("Choose operation (1-4): "); int choice=Integer.parseInt(sc.nextLine());
            System.out.print("Enter first number: "); double a=Double.parseDouble(sc.nextLine());
            System.out.print("Enter second number: "); double b=Double.parseDouble(sc.nextLine());
            double answer;
            switch(choice){
                case 1 -> answer=c.add(a,b);
                case 2 -> answer=c.subtract(a,b);
                case 3 -> answer=c.multiply(a,b);
                case 4 -> answer=c.divide(a,b);
                default -> {System.out.println("Invalid operation."); return;}
            }
            System.out.println("Result: "+answer);
        } catch(NumberFormatException e){System.out.println("Enter valid numbers.");}
          catch(ArithmeticException e){System.out.println("Error: "+e.getMessage());}
    }
}
