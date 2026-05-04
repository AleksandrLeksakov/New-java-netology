package ru.netology;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите целое число");
        int x = sc.nextInt();

        if (x <=10 || x <=0) {
            System.out.println(x + "  Зачет");
        } else {
            System.out.println(x + "  Неут ");
        }

    }
}
