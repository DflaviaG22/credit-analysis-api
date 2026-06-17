package credit.analysis.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnaliseScoreResponse {

    private Integer score;
    private String classificacao;
    private String faixaRisco;
}
