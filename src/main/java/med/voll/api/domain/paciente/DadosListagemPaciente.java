package med.voll.api.domain.paciente;

public record DadosListagemPaciente(int id,
                                    String nome,
                                    String email,
                                    String telefone,
                                    String cpf) {

    public DadosListagemPaciente (Paciente paciente){
        this(paciente.getId() ,paciente.getNome(), paciente.getEmail(), paciente.getTelefone(), paciente.getCpf());
    }
}
