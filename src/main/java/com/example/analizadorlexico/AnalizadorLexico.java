package com.example.analizadorlexico;

import java.util.Scanner;

public class AnalizadorLexico {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("--- Analizador Léxico Interactivo ---");
        System.out.print("Ingrese la línea de código a analizar: ");
        String codigo = leer.nextLine();

        // Separar por espacios para identificar tokens [cite: 39]
        String[] tokens = codigo.split(" ");

        System.out.println("\nResultado del análisis:");
        for (String token : tokens) {
            // 1. Palabras Reservadas [cite: 26, 27]
            if (token.matches("int|float|double|char|String|if|else|for|while")) {
                System.out.println(String.format("%-15s -> Palabra reservada", token));
            }
            // 2. Números (Enteros y Decimales) [cite: 31, 32]
            else if (token.matches("[0-9]+(\\.[0-9]+)?")) {
                System.out.println(String.format("%-15s -> Número", token));
            }
            // 3. Operadores [cite: 41]
            else if (token.matches("[+\\-*/=<>!]+")) {
                System.out.println(String.format("%-15s -> Operador", token));
            }
            // 4. Símbolos/Delimitadores [cite: 33, 34]
            else if (token.matches("[;(),{}]")) {
                System.out.println(String.format("%-15s -> Símbolo", token));
            }
            // 5. Identificadores (Variables/Métodos) [cite: 29, 30]
            else if (token.matches("[a-zA-Z_][a-zA-Z0-9_]*")) {
                System.out.println(String.format("%-15s -> Identificador", token));
            }
            // 6. Desconocido
            else {
                System.out.println(String.format("%-15s -> Error: Token no reconocido", token));
            }
        }
        leer.close();
    }
}
