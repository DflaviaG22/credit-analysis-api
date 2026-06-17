package credit.analysis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnaliseCreditoResponse {

    private boolean aprovado;
    private String motivo;
    private Integer limiteCredito;
    private Integer valorSolicitado;
    private Integer valorAprovado;
}
