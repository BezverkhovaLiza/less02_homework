package edu.src1.less02.start;
import java.util.Scanner;

public class Task03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();

        double c = (a + b) / 2;

        System.out.println("Среднее арифметическое = " + c);
    }
}
