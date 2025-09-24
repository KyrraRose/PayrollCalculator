package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        //Hello, mr. scanner!
        Scanner keyboard = new Scanner(System.in);

        //So you'd like to get paid?
        System.out.println("\nWhat, you'd like to get paid for your time aboard the ship? Well, alright then...");

        //First we need your name
        System.out.println("What's yer name?");
        String employeeName = keyboard.nextLine();
        System.out.printf("%s? Did I 'ear that right? I wouldn't 'uf picked it meself..\n",employeeName);

        //how long did you work?
        System.out.printf("Alright %s, how many 'ours did ye work fer?\n",employeeName);
        float hoursWorked = keyboard.nextFloat();
        keyboard.nextLine();//CRLF
        if (hoursWorked < 80) {
            System.out.printf("Sheesh, I don' know what yer complainin' fer. 'Tis only %.0f hours.\n\n", hoursWorked);
        }else{
            System.out.printf("%.0f hours? Sounds about right for that ship.\n\n",hoursWorked);
        }

        //what's the rate?
        System.out.printf("Now, what was yer agreed upon hourly rate?\nDon't lie to me %s, I will ask the Captain later.",employeeName);
        float hourlyRate = keyboard.nextFloat();
        keyboard.nextLine();//CRLF
        System.out.println("Alright, now give me a minute while I get yer gold.\n...\n");

        if (hoursWorked>=40){
            double grossPay = ((hoursWorked-40)*(hourlyRate*1.5))+(40*hourlyRate);
            System.out.printf("Here ye are %s, for yer %.2f hours worked among the crew you've earned %.2f gold doubloons. What a haul!\nYou're comin' with us to the port tavern later, right? I've got some bets to make...",employeeName,hoursWorked,grossPay);
        }else{
            double grossPay = hourlyRate*hoursWorked;
            System.out.printf("Here ye are %s, for yer %.0f hours worked among the crew you've earned %.2f gold doubloons.\nDon't spend it all in one place! Some of 'em might be cursed...\n",employeeName,hoursWorked,grossPay);
        }








    }
}
