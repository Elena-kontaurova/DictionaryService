package lenok.dictService.dto.request.dictionaryRecord;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Jacksonized
@Builder
@Getter
public class CreateDictionaryRecordRequest {

    @NotBlank
    private String keyValue;

    @NotBlank
    private String value;

    @NotNull
    private UUID dictionaryId;

}
