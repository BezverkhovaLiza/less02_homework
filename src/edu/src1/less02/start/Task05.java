package edu.src1.less02.start;
import java.util.Scanner;

public class Task05 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double dlin = sc.nextDouble();
        double shir = dlin / 2;

        double plosh = dlin * shir;

        System.out.print("Площадь прямоугольника = " + plosh + " см^2");
    }
}
