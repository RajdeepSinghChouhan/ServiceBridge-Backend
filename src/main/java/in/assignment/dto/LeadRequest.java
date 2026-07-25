package in.assignment.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LeadRequest 
{

	@NotBlank
    private String fullName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String phone;

    private String company;

    @NotBlank
    private String service;

    @NotBlank
    private String budget;

    @NotBlank
    private String projectDescription;

    private String preferredContactMethod;
}
