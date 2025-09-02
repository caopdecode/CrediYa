package co.com.crediya.model.solicitude;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Solicitude {
    private String idSolicitude;
    private Double amount;
    private String term;
    private String email;
    private String idStateFk;
    private String idTypeFk;
}
