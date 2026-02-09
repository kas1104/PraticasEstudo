package AtvPOO;

import java.util.Scanner;
import Carro.entity.Carro;


public class AtvPoo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Carro carroObjeto = new Carro();
        String[] carrosNome;
        Double[] carrosValor;

        //Definir o nome dos carros
        System.out.println("Digite quantos carros você quer colocar: ");
        Carro.quantidadeCarros = sc.nextInt();

        carrosNome = new String[Carro.quantidadeCarros];

        if(carrosNome.length <= 50) {
            sc.nextLine();
            for (int x = 0; x < carrosNome.length; x++) {
                System.out.println("Digite o nome do carro que você quer colocar na lista que está na posição " + (x + 1) + ":");
                carroObjeto.nome = sc.nextLine();
                carrosNome[x] = carroObjeto.nome;
            }
        }
        else{
            System.out.println("Digite um valor menor que 50!!");
            main(new String[0]);
        }

        for(int x = 0; x < carrosNome.length; x++){
            System.out.println(carrosNome[x]);
        }


    }

}
