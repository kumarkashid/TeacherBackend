package upsc.upse.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateClassRequest {

    @NotBlank
    private String name;

    private String stream;
    private String image;
}
