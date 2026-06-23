package credit.analysis.service;

import credit.analysis.dto.response.*;
import org.springframework.stereotype.Service;

import credit.analysis.dto.request.CreditAnalysisRequest;

import java.time.LocalDate;
import java.time.Period;

@Service
public class CreditAnalysisService {

    public DataPreparationResponse prepareData(CreditAnalysisRequest request) {

        DataPreparationResponse response = new DataPreparationResponse();

        DadosPessoaisResponse dadosPessoais = new DadosPessoaisResponse();
        dadosPessoais.setCpf(request.getCpf());
        dadosPessoais.setIdade(calculoIdade(request.getDataNascimento()));

        AnaliseCreditoResponse analiseCredito = new AnaliseCreditoResponse();
        AnaliseScoreResponse analiseScore = new AnaliseScoreResponse();
        HistoricoResponse historico = new HistoricoResponse();
        RestricoesResponse restricoes = new RestricoesResponse();
        SituacaoFinanceiraResponse situacaoFinanceira = new SituacaoFinanceiraResponse();

        response.setDadosPessoaisResponse(dadosPessoais);
        response.setAnaliseCreditoResponse(analiseCredito);
        response.setAnaliseScoreResponse(analiseScore);
        response.setHistoricoResponse(historico);
        response.setRestricoesResponse(restricoes);
        response.setSituacaoFinanceiraResponse(situacaoFinanceira);

        return response;
    }

    public static Integer calculoIdade(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            return null;
        }

        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}

