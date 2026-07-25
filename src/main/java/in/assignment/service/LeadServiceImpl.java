package in.assignment.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import in.assignment.dto.LeadRequest;
import in.assignment.dto.LeadResponse;
import in.assignment.entity.Lead;
import in.assignment.entity.LeadStatus;
import in.assignment.exception.LeadNotFoundException;
import in.assignment.exception.StatusInvalidException;
import in.assignment.repo.LeadRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class LeadServiceImpl implements LeadService
{

	private final LeadRepository	 repo;
	
	@Override
	public LeadResponse createLead(LeadRequest request) 
	{
		log.info("Request come to createLead");
		Lead lead = mapDtoToObject(request);
		lead.setStatus(LeadStatus.NEW);
		Lead savedLead = repo.save(lead);
		return mapObjectToResponseDto(savedLead);
	}

	@Override
	public List<LeadResponse> getAllLeads() 
	{
		List<Lead> all = repo.findAll();
		List<LeadResponse> list = new ArrayList<>();
		for(Lead lead : all)
		{
			LeadResponse responseDto = mapObjectToResponseDto(lead);
			list.add(responseDto);
		}
		return list;
	}

	@Override
	public LeadResponse getLeadById(Long id) 
	{
		Lead byId = repo.findById(id)
				 .orElseThrow(() -> new LeadNotFoundException("Lead not found with id: " + id));
		LeadResponse responseDto = mapObjectToResponseDto(byId);
		return responseDto;
	}

	@Override
	public String updateStatusById(Long id, String status)
	{
	
		Lead lead = repo.findById(id)
	            .orElseThrow(() -> new LeadNotFoundException("Lead not found with id: " + id)
	            );

	    LeadStatus newStatus = parseStatus(status);

	    lead.setStatus(newStatus);

	    repo.save(lead);

	    return "Status Updated";
		
	}
	
	private Lead mapDtoToObject(LeadRequest request)
	{
		Lead lead = new Lead();
		lead.setFullName(request.getFullName());
		
		lead.setEmail(request.getEmail());
		
		lead.setPhone(request.getPhone());
		lead.setCompany(request.getCompany());
		lead.setService(request.getService());
		lead.setBudget(request.getBudget());
		lead.setPreferredContactMethod(request.getPreferredContactMethod());
		lead.setProjectDescription(request.getProjectDescription());
		return lead;
	}
	
	private LeadResponse mapObjectToResponseDto(Lead lead)
	{
		LeadResponse response = new LeadResponse();
		response.setId(lead.getId());
	    response.setFullName(lead.getFullName());
	    response.setEmail(lead.getEmail());
	    response.setPhone(lead.getPhone());
	    response.setCompany(lead.getCompany());
	    response.setService(lead.getService());
	    response.setBudget(lead.getBudget());
	    response.setProjectDescription(
	        lead.getProjectDescription()
	    );
	    response.setPreferredContactMethod(
	        lead.getPreferredContactMethod()
	    );
	    response.setStatus(lead.getStatus());
		
		return response;
	}
	
	private LeadStatus parseStatus(String status) {

	    try {
	        return LeadStatus.valueOf(
	                status.trim().toUpperCase()
	        );

	    } catch (IllegalArgumentException | NullPointerException e) {

	        throw new StatusInvalidException(
	                "Invalid status: " + status
	        );
	    }
	}
}
