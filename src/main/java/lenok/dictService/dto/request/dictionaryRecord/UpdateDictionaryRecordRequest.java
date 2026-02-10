package lenok.dictService.dto.request.dictionaryRecord;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Builder
@Getter
@Jacksonized
public class UpdateDictionaryRecordRequest {
    @NotBlank
    private String keyValue;

    @NotBlank
    private String value;

    @NotNull
    private UUID dictionaryId;
}
