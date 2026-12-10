package authentication.Dtos;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ResponseUser {
    private String name;
    private String email;
    private String address;
    private Integer age;
}
