public class Recepcao {
    public void atender(Paciente paciente) {
        System.out.println(paciente.getNome() + " foi atendido!");
    }
    public void encaminhar(Paciente paciente) {
        System.out.println("Encaminhando " + paciente.getNome() + ".");
    }
    public void finalizaAtendimento(Paciente paciente) {
        System.out.println("Atendimento do paciente " + paciente.getNome() + " foi finalizado!" );
    }
}
