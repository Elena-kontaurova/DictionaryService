package lenok.dictService.repository;

import lenok.dictService.dto.request.dictionaryRecord.SearchDictionaryRecordRequest;
import lenok.dictService.model.DictionaryRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface DictionaryRecordRepository extends JpaRepository<DictionaryRecord, UUID> {
    List<DictionaryRecord> findByDictionaryId(UUID dictionaryId);

    @Query("""
            SELECT d
            FROM DictionaryRecord d
            WHERE (:#{#request.dictionaryIds} IS NULL
                    OR d.dictionaryId IN :#{#request.dictionaryIds})
                AND (:#{#request.searchString} IS NULL
                    OR LOWER(d.keyValue) LIKE LOWER(CONCAT('%', :#{#request.searchString}, '%'))
                    OR LOWER(d.value) LIKE LOWER(CONCAT('%', :#{#request.searchString}, '%'))
                    )
            """)
    List<DictionaryRecord> findBySearchRequest(SearchDictionaryRecordRequest request);
}
