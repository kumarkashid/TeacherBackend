package upsc.upse.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SelectClassRequest {

    @NotEmpty
    private List<Long> classIds;
}
