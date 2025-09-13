public class Pet {
    private String nome;
    private String tipo;
    private String raca;
    private int idade;
    private String tutor;

    public Pet(String nome, String tipo, String raca, int idade, String tutor) {
        this.nome = nome;
        this.tipo = tipo;
        this.raca = raca;
        this.idade = idade;
        this.tutor = tutor;
    }

    public String getResumo() {
        return "Pet: " + nome + ", Tipo: " + tipo + ", Raça: " + raca +
                ", Idade: " + idade + ", Tutor: " + tutor;
    }
}