package credit.analysis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SituacaoFinanceiraResponse {

    private Integer rendaMensal;
    private Integer comprometimentoRenda;
    private String nivelEndividamento;
    private String perfilCliente;

}
