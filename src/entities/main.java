
package entities;

import java.util.Locale;
import java.util.Scanner;

public class main {

public static void main(String[] args) {

    //Suany
    Scanner sc = new Scanner (System.in);
sc.useLocale(Locale.US);

     System.out.println("Digite a primeira nota: ");
     double nota1= sc.nextDouble();

     System.out.println("Digite a segunda nota: ");
     double nota2 = sc.nextDouble();

     double mediaSuany = (nota1 + nota2) /2;


    //Thiago
     System.out.println("Digite a primeira nota: ");
     double nota1Thiago = sc.nextDouble();

     System.out.println("Digite a segunda nota: ");
     double nota2Thiago = sc.nextDouble();

     double mediaThiago = (nota1Thiago + nota2Thiago) /2;


     //Resultado Suany

    if (mediaSuany >7) {
        System.out.println("Suany foi Aprovada!");

    } else {
        System.out.println("Suany foi Reprovada!");

        //Resultado Thiago

        if (mediaThiago >7){
            System.out.println("Thiago foi Aprovado!");
        } else {
            System.out.println("Thiago foi reprovado!");
        }

    }


     sc.close();
    }
    }


