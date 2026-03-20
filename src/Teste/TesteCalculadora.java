package Teste;

import models.Calculadora;

import java.util.Scanner;


public class TesteCalculadora {
    public static void main(String[] args){

    Scanner leitor = new Scanner(System.in);

    System.out.println("models.Calculadora");
    Calculadora calculadora = new Calculadora();
    System.out.println("Dígite  o 1 numero:");
    calculadora.numero1 =leitor.nextDouble();
    System.out.println("Dígite o 2 numero:");
    calculadora.numero2 =leitor.nextDouble();

    calculadora.somar();
    calculadora.exibirResultado();
    System.out.println("Subtração = " + calculadora.subtrair());
    double sub = calculadora.subtrair();
    System.out.println(sub);
    System.out.println(calculadora.exibir(sub, "Subtração"));
    System.out.println(calculadora.dividir());
    calculadora.multiplicacao("Multiplicação");
    }
}
