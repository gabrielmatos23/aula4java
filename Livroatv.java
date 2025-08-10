public class Livroatv{
    private String titulo;
    private String autor;
    private int ano;

    public String getTitulo() {return titulo;}
    public String getAutor() {return autor;}
    public int getAno() {return ano;}

    public void setTitulo (String titulo) {
        this.titulo = titulo;
    }

    public void setAutor (String autor) {
        this.autor = autor;
    }

    public void setAno (int ano) {
        if (ano > 0) {
            this.ano = ano; 
        }
       else {
            this.ano = 0;
            System.out.println("Ano inválido. Definido como 0.");
        }
}