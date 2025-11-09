package ItemBiblioteca;

public class ItemBiblioteca {
        protected String codigo;
        protected String titulo;

        public ItemBiblioteca(String codigo, String titulo) {
            this.codigo = codigo;
            this.titulo = titulo;
        }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getTipo(){
            return "Item genérico";
    }

    public void exibirInfo(){
        System.out.println("Código do livro: " + this.codigo);
        System.out.println("Titulo do livro: " + this.titulo);
    }

}
