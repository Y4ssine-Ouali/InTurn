package com.inturn.inturn_app.dto.response;

import com.inturn.inturn_app.enums.WorkDay;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class CompanyResponse extends UserResponse {
    private String websiteUrl;
    private Integer industryId;
    private String industryName;
    private WorkDay startWorkDay;
    private WorkDay endWorkDay;
}
