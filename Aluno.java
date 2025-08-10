public class Aluno{
    private String nome;
    private float nota;

    public Aluno(String nome) {
        this.nome = nome;
        this.nota = 0; 
    }

    public void adicionarNota(float valor) {
        if (valor > 0 && (this.nota + valor) <= 10) {
            this.nota += valor;
            System.out.println("Nota adicionada com sucesso!");
        } else {
            System.out.println("Valor inválido para adicionar nota.");
        }
    }

    public void retirarNota(float valor) {
        if (valor > 0 && valor <= this.nota) {
            this.nota -= valor;
            System.out.println("Nota retirada com sucesso!");
        } else {
            System.out.println("Valor inválido para retirar nota.");
        }
    }
}
