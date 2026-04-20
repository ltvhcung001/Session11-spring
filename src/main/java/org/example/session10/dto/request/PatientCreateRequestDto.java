package org.example.session10.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PatientCreateRequestDto {
    private String fullName;
    private String email;
    private String phone;
    private Integer age;
}
