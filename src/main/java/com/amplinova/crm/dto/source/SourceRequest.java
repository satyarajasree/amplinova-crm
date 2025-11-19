package com.amplinova.crm.dto.source;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SourceRequest {

    @NotBlank(message = "Source name is required")
    private String name;
}
