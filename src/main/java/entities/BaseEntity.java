package entities;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class BaseEntity {
    private String createdDateTime;
    private Long id;

    public void setCreatedDateTime(){
        createdDateTime = LocalDateTime.now().toString();
    }
}
