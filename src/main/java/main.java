import java.util.Scanner;

public class main {
    
    
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        System.out.println("Qual seu peso: ");
        double peso = sc.nextDouble();

        System.out.println("Qual sua altura: ");
        double altura = sc.nextDouble();

        double imc = peso/(altura * altura);

        if(imc < 18.50) {
            System.out.println("Abaixo do peso . imc: " + imc);
        }else if (imc >= 18.50 && imc < 24.90 ) {
            System.out.println("peso normal imc: " + imc);
        }else if (imc >= 24.90 && imc < 30.00) {
            System.out.println("Sobrepeso imc: " + imc);
        }else{
            System.out.println("Obesidade imc:" + imc);
        }


    }

}
