package academy.introducao;

public class Exercicios {
    public static void main(String[] args) {
        double salario = 70000;
        double primeiroImposto = 9.70 / 100;
        double segundoImposto = 37.35 / 100;
        double terceiroImposto = 49.50/100;
        double valorImposto;

        if(salario <= 34712){
            valorImposto = salario * primeiroImposto;
        }else if(salario <= 68507){
            valorImposto = salario * segundoImposto;
        }else{
            valorImposto = salario * terceiroImposto;
        }
        System.out.println(valorImposto);
    }
}
