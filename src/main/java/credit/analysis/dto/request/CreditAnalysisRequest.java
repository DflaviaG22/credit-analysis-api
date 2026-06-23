package credit.analysis.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreditAnalysisRequest {

    private String cpf;
    private String rendaMensal;
    private String valorSolicitado;
    private Integer prazoMeses;

    @NotNull(message = "A data de nascimento precisa ser informada.")
    private LocalDate dataNascimento;

}

