package credit.analysis.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreditAnalysisRequest {

    private String cpf;
    private String rendaMensal;
    private String valorSolicitado;
    private Integer prazoMeses;

}

