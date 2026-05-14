public abstract class MediadorClinicia {
    Recepcao recepcao;
    Laboratorio laboratorio;
    Enfermagem enfermagem;

    public MediadorClinicia(Recepcao recepcao, Laboratorio laboratorio, Enfermagem enfermagem) {
        this.recepcao = recepcao;
        this.laboratorio = laboratorio;
        this.enfermagem = enfermagem;
    }

    abstract void atenderPaciente(Paciente paciente);
    abstract void medicoSolicita(Medico medico);
    abstract void preparaPaciente(Paciente paciente);
    abstract void finalizaAtendimento(Paciente paciente);
}
