package com.amplinova.crm.dto.source;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SourceResponse {
    private Long id;
    private String name;
    private String createdBy;
    private String createdAt;
}
