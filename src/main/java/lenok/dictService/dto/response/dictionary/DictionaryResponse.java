package lenok.dictService.dto.response.dictionary;

import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

import java.util.UUID;

@Jacksonized
@Builder
@Getter
public class DictionaryResponse {
    private UUID id;
    private String name;
    private String keyRegexp;
}
