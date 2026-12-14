
package com.example;

import java.util.Scanner;

public class AreaOfCircle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        double radius = sc.nextDouble();

        double area = Math.PI * radius * radius;

        System.out.println("Radius of Circle: " + radius);
        System.out.println("Area of Circle: " + area);

        sc.close();
    }
}
