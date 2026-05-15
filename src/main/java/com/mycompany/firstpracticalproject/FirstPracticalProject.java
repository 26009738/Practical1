/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstpracticalproject;

/**
 *
 * @author ROTONDWA
 */
import java.util.Scanner;

public class FirstPracticalProject {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name;
        System.out.println("Enter your name:");
        name = input.nextLine();
        System.out.println("Your name is:" + name);
        input.close();
    }
}
