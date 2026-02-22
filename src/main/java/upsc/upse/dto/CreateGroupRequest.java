package upsc.upse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import upsc.upse.entity.GroupType;

import java.util.List;

@Data
public class CreateGroupRequest {
    
    @NotBlank
    private String name;
    
    private String description;
    
    @NotNull
    private GroupType groupType; // BATCH or SUBJECT
    
    @NotNull
    private Long classId;
    
    private Long subjectId; // required if groupType is SUBJECT
    
    private List<Long> studentIds;
}
