package edu.src1.less02.start;
import java.util.Scanner;

public class Task04 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Маленьких бидонов:");
        double n = sc.nextDouble();

        System.out.println("Больших бидонов:");
        double m = sc.nextDouble();

        double b = (80 / n + 12) * m;
        System.out.println("Литров молока в больших бидонах: " + b + " л");
    }
}
