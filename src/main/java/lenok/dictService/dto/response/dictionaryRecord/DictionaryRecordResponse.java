package lenok.dictService.dto.response.dictionaryRecord;

import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Jacksonized
@Builder
@Getter
public class DictionaryRecordResponse {
    private UUID id;
    private String keyValue;
    private String value;
    private UUID dictionaryId;
}
