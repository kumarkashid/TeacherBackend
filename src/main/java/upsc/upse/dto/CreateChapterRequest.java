package upsc.upse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateChapterRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Long subjectId;
}
