package credit.analysis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DataPreparationResponse {
    
    private AnaliseCreditoResponse analiseCreditoResponse;
    private AnaliseScoreResponse analiseScoreResponse;
    private HistoricoResponse historicoResponse;
    private RestricoesResponse RestricoesResponse;
    private SituacaoFinanceiraResponse situacaoFinanceiraResponse;
    private DadosPessoaisResponse dadosPessoaisResponse;
}
