package credit.analysis.controller;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import credit.analysis.dto.request.CreditAnalysisRequest;
import credit.analysis.dto.response.DataPreparationResponse;
import credit.analysis.service.CreditAnalysisService;

@RestController
@RequestMapping ("/api/v1/credit-analysis")
public class CreditAnalysisController {

    private final CreditAnalysisService creditAnalysisService;

    public CreditAnalysisController(CreditAnalysisService creditAnalysisService) {
        this.creditAnalysisService = creditAnalysisService;
    }

    @PostMapping
    public DataPreparationResponse dataTransfer(@Valid @RequestBody CreditAnalysisRequest request) {
        return new CreditAnalysisService().prepareData(request);
    }

}
