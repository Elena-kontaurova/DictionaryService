package lenok.dictService.dto.request.dictionaryRecord;

import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

import java.util.List;
import java.util.UUID;

@Jacksonized
@Builder
@Getter
public class SearchDictionaryRecordRequest {
    private List<UUID> dictionaryIds;
    private String searchString;
}
