package Main;
import ItemBiblioteca.ItemBiblioteca;
import Livro.Livro;
import Revista.Revista;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List < ItemBiblioteca> acervo = new ArrayList < ItemBiblioteca >();

        System.out.println("--------Cadastro de Livros ---------");
        System.out.println("Digite o codigo do livro: ");
        String codigo = sc.nextLine();
        System.out.println("Digite o título do livro: ");
        String titulo = sc.nextLine();
        System.out.println("Digite o nome do autor do livro: ");
        String autor = sc.nextLine();
        Livro livro1 = new Livro(codigo, titulo, autor);
        acervo.add(livro1);

        System.out.println("--------Cadastro de revistas--------");
        System.out.println("Digite o codigo da revista: ");
        String codigo2 = sc.nextLine();
        System.out.println("Digite o título da revista: ");
        String titulo2 = sc.nextLine();
        System.out.println("Digite o nome do autor da revista: ");
        String autor2 = sc.nextLine();
        Revista revista1 = new Revista(codigo2, titulo2, autor2);
        acervo.add(revista1);

        System.out.println("--------Cadastro de Livros ---------");
        System.out.println("Digite o codigo do segundo livro: ");
        String codigo3 = sc.nextLine();
        System.out.println("Digite o título do segundo livro: ");
        String titulo3 = sc.nextLine();
        System.out.println("Digite o nome do autor do segundo livro: ");
        String autor3 = sc.nextLine();
        Livro livro2 = new Livro(codigo3, titulo3, autor3);
        acervo.add(livro2);

        for (ItemBiblioteca f : acervo) {
            System.out.println(f.getTipo());
            f.exibirInfo();
        }

        System.out.println("Qual livro deseja remover? 0/1/2");
        int remover = sc.nextInt();
        acervo.remove(remover);

        for (ItemBiblioteca f : acervo) {
            System.out.println(f.getTipo());
            f.exibirInfo();
        }

        sc.close();
    }
}
