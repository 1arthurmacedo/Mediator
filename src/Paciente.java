public class Paciente {
    private String nome;

    public Paciente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void chegar() {
        System.out.println(nome + " chegou para ser atendido!");

    }
}
