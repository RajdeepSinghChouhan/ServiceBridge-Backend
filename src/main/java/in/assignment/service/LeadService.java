package in.assignment.service;

import java.util.List;

import in.assignment.dto.LeadRequest;
import in.assignment.dto.LeadResponse;

public interface LeadService {

	public LeadResponse createLead(LeadRequest request);
	
	public List<LeadResponse> getAllLeads();
	
	public LeadResponse getLeadById(Long id);
	
	public String updateStatusById(Long id,String status);
	
}
