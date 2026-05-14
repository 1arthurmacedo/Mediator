public class Medico {
    private String nome;

    public Medico(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void solicitarExame() {
        System.out.println("Dr. " + nome + " solicitou o exame!");
    }
}
