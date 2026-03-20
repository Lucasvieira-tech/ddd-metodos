package models;

public class Calculadora {

    public double numero1;

    public double numero2;

    public double resultado;

     public void exibirResultado(){
       System.out.println("resultado");
    }
     public void somar(){
         resultado = numero1 + numero2;
    }
  //metodo com retorno
    public double subtrair(){
         return  numero1 - numero2;

    }
  //metodo  sem parametro
    public String exibir(double valor, String operacao){
    return operacao + "=" + valor;

    }
   //Metodo multiplicar e dividir
    public  String dividir(){
       if (numero2 > 0){
           resultado = numero1/numero2
           return "Divisão = "  + resultado;
       }
       return "Não é possível dividir";
    }
}
