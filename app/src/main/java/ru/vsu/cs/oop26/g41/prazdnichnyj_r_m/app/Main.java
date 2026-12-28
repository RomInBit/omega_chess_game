package ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.app;

import ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.omega_chess_game.core.Example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a: ");
        int a = scanner.nextInt();
        System.out.printf("Result is: %d", Example.solve(a));
    }
}
