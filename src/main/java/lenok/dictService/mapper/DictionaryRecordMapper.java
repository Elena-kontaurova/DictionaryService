package lenok.dictService.mapper;

import lenok.dictService.dto.request.dictionaryRecord.CreateDictionaryRecordRequest;
import lenok.dictService.dto.request.dictionaryRecord.UpdateDictionaryRecordRequest;
import lenok.dictService.dto.response.dictionaryRecord.DictionaryRecordResponse;
import lenok.dictService.model.DictionaryRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DictionaryRecordMapper {
    DictionaryRecordResponse toDictionaryRecordResponse(DictionaryRecord dictionaryRecord);
    DictionaryRecord fromCreateDictionaryRecordRequest(CreateDictionaryRecordRequest request);
    void updateDictionaryRecordRequest(UpdateDictionaryRecordRequest request, @MappingTarget DictionaryRecord dictionaryRecord);
}
