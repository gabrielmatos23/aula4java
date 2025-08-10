class Animal{
    private String nome;
    private String especie;

     public Animal(String nome, String especie) {
        this.nome = nome;
        this.especie = especie;
    }

    public void consultarAnimal() {
        System.out.println("Nome: " + nome + " | Espécie: " + especie);
    }

    public void mudarNome(String novoNome) {
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            this.nome = novoNome;
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println("Nome inválido! Não foi alterado.");
        }
    }
}

