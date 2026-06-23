package credit.analysis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HistoricoResponse {

    private Integer quantidadeConsultasUltimos30Dias;
    private Integer quantidadeContratosAtivos;
    private Integer tempoRelacionamentoMeses;

}
