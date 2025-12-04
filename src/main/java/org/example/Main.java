package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Wprowadź tekst jawny (małe litery i spacje): ");
        String text = scanner.nextLine();

        System.out.print("Wprowadź klucz szyfrowania (liczba całkowita): ");
        int key = scanner.nextInt();

        Szyfr szyfr = new Szyfr(text, key);
        String zaszyfrowany = szyfr.encrypt();

        System.out.println("Tekst zaszyfrowany: " + zaszyfrowany);
    }
}
