package med.voll.api.domain.consulta;

import med.voll.api.domain.ValidacaoException;
import med.voll.api.domain.consulta.validacoes.ValidadorAgendamentoDeConsulta;
import med.voll.api.domain.consulta.validacoes.ValidadorCancelamentoDeConsulta;
import med.voll.api.domain.medico.Medico;
import med.voll.api.domain.medico.MedicoRepository;
import med.voll.api.domain.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendaDeConsultas {

    @Autowired
    private ConsultaRepository consultarepository;

    @Autowired
    private MedicoRepository medicorepository;

    @Autowired
    private PacienteRepository pacienterepository;

    @Autowired
    private List<ValidadorAgendamentoDeConsulta> validadores;

    @Autowired
    private List<ValidadorCancelamentoDeConsulta> validadoresCancelamento;

    public DadosDetalhamentoConsulta agendar(DadosAgendamentoConsulta dados){

        if (!pacienterepository.existsById(dados.idPaciente())){
            throw new ValidacaoException("Id do paciente informado não existe!");
        }

        if (dados.idMedico() != null && !medicorepository.existsById(dados.idMedico())){
            throw new ValidacaoException("Id no medico informado não existe!");
        }

        validadores.forEach(v -> v.validar(dados));

        var medico = escolherMedicos(dados);
        if (medico == null){
            throw new ValidacaoException("Não temos medicos disponiveis na data em questão!");
        }

        var paciente = pacienterepository.findById(dados.idPaciente()).get();
        var consulta = new Consulta(null, medico, paciente, dados.data(), null);

        consultarepository.save(consulta);

        return new DadosDetalhamentoConsulta(consulta);
    }

    private Medico escolherMedicos(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() != null){
            return medicorepository.getReferenceById(dados.idMedico());
        }

        if (dados.especialidade() == null){
            throw new ValidacaoException("Especialidade é obrigatoria quando o medico não for selecionado!");
        }

        return medicorepository.escolherMedicoAleatorioLivreNaData(dados.especialidade(), dados.data());


    }

    public void cancelar(DadosCancelamentoConsulta dados) {
        if (!consultarepository.existsById(dados.idConsulta())) {
            throw new ValidacaoException("Id da consulta informado não existe!");
        }

        validadoresCancelamento.forEach(v -> v.validar(dados));

        var consulta = consultarepository.getReferenceById(dados.idConsulta());
        consulta.cancelar(dados.motivo());
    }
}
