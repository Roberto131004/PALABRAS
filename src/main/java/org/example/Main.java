package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca la palabra 1: ");
        String palabra = sc.nextLine();
        System.out.println("Introduzca la palabra 2: ");
        String palabra2 = sc.nextLine();

        if (palabra.length()>palabra2.length()) {
            int diferencia = palabra.length()-palabra2.length();
            System.out.println("la palabra mas larga es:  " + palabra);
            System.out.println("es mas larga por: " + diferencia +" letras");
        } else if(palabra2.length()>palabra.length()) {
            int diferencia = palabra2.length()-palabra.length();
            System.out.println("la palabra mas larga es:  " + palabra2);
            System.out.println("es mas larga por: "+diferencia+" letras");
        }else {
            System.out.println("ambas palaras son iguales:");
        }

    }
}