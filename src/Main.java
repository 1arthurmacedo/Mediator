public class Main {
    public static void main(String[] args) {
        Paciente paciente = new Paciente("Arthur");
        Medico medico = new Medico("Bruno");
        Enfermagem enfermagem = new Enfermagem();
        Recepcao recepcao = new Recepcao();
        Laboratorio laboratorio = new Laboratorio();

        MediadorClinicia mediador = new CentralAtendimentoClinica(recepcao, laboratorio, enfermagem);

        mediador.atenderPaciente(paciente);
        mediador.medicoSolicita(medico);
        mediador.finalizaAtendimento(paciente);
    }
}