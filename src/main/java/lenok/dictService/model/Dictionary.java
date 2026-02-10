package lenok.dictService.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Setter
@Getter
@Table(name = "dictionaries")
@Entity
@NoArgsConstructor
public class Dictionary {
    @Id
    @UuidGenerator
    private UUID id;
    private String name;
    private String keyRegexp;
}
