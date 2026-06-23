package credit.analysis.dto.response;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
public class DadosPessoaisResponse {

    private String cpf;
    private String nome;
    private Integer idade;
}
