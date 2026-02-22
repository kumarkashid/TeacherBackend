package upsc.upse.dto;

import lombok.Builder;
import lombok.Data;
import upsc.upse.entity.GroupType;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class GroupResponse {
    private Long id;
    private String name;
    private String description;
    private GroupType groupType;
    private Long classId;
    private String className;
    private Long subjectId;
    private String subjectName;
    private List<StudentDTO> students;
    private LocalDateTime createdAt;
}
