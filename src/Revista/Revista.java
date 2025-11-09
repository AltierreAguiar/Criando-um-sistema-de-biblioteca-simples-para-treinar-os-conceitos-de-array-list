package Revista;

import ItemBiblioteca.ItemBiblioteca;

public class Revista extends ItemBiblioteca {
    private String edicao;

    public Revista(String codigo, String titulo, String edicao) {
        super(codigo, titulo);
        this.edicao = edicao;
    }

    @Override
    public String getTipo(){
        return "Revista";
    }

    @Override
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Número da edição: " + this.edicao);
    }
}
