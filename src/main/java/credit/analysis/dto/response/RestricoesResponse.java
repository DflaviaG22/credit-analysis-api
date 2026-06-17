package credit.analysis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestricoesResponse {

    private boolean possuiRestricao;
    private Integer quantidadeRestricoes;
    private Integer valorTotalDividas;

}
