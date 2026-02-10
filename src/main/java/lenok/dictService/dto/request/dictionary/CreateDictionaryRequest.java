package lenok.dictService.dto.request.dictionary;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;



@Jacksonized
@Getter
@Builder
public class CreateDictionaryRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String keyRegexp;
}
