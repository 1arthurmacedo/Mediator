public class CentralAtendimentoClinica extends MediadorClinicia{

    public CentralAtendimentoClinica(Recepcao recepcao, Laboratorio laboratorio, Enfermagem enfermagem) {
        super(recepcao, laboratorio, enfermagem);
    }

    @Override
    void atenderPaciente(Paciente paciente) {
        paciente.chegar();
        recepcao.atender(paciente);
    }

    @Override
    void medicoSolicita(Medico medico) {
        medico.solicitarExame();
        laboratorio.resultadoExame();
    }

    @Override
    void preparaPaciente(Paciente paciente) {
        enfermagem.prepararPaciente(paciente);
    }

    @Override
    void finalizaAtendimento(Paciente paciente) {
        recepcao.finalizaAtendimento(paciente);
    }
}
