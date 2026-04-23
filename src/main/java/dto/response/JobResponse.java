package com.manasa.smarthire.dto.response;

import com.manasa.smarthire.entity.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class JobResponse {
    private Long id;
    private String companyName;
    private String jobTitle;
    private ApplicationStatus status;
    private String dateApplied;
    private String applicationLink;
}
