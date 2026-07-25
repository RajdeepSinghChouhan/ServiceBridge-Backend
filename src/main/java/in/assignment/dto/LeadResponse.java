package in.assignment.dto;

import in.assignment.entity.LeadStatus;
import lombok.Data;

@Data
public class LeadResponse {

	private Long id;
	private String fullName;
	private String email;
	private String phone;
	private String company;
	private String service;
	private String budget;
	private String projectDescription;
	private String preferredContactMethod;
	private LeadStatus status;
}
