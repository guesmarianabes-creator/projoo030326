package org.example;

public class Main {
    static void validarIdade (int idade) {
        if (idade <= 18) {
            throw new IllegalArgumentException("Idade minina é 18!");
        }
        System.out.println("Acesso Liberado");
    }
    public static void main(String[] args) {
        validarIdade(15);
    }
}