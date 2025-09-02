package co.com.crediya.model.type;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Type {
    private String idType;
    private String name;
    private String description;
}
