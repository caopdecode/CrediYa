package co.com.crediya.model.type;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Type {
    private String idType;
    private String name;
    private Double minAmount;
    private Double maxAmount;
    private Double interestRate;
    private String automaticValidation;
}
