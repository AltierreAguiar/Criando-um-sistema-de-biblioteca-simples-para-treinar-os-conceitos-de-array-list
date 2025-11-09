package Livro;

import ItemBiblioteca.ItemBiblioteca;

public class Livro extends ItemBiblioteca {
    private String autor;

    public Livro(String codigo, String titulo, String autor) {
        super(codigo, titulo);
        this.autor = autor;
    }

    @Override
    public String getTipo() {
        return "Livro";
    }

    @Override
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Autor: " + autor);
    }

}
