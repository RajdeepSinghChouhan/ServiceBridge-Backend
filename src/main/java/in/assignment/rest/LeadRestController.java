package in.assignment.rest;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.assignment.dto.LeadRequest;
import in.assignment.dto.LeadResponse;
import in.assignment.service.LeadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RequestMapping("/api")
@RestController
@RequiredArgsConstructor
public class LeadRestController 
{
	
	private final LeadService serviceInterface;
	
	@PostMapping("/leads")
	public ResponseEntity<LeadResponse> addLead(@Valid @RequestBody LeadRequest request)
	{
		LeadResponse lead = serviceInterface.createLead(request);
		return ResponseEntity.ok(lead);
	}
	
	@GetMapping("/leads/admin")
	public ResponseEntity<List<LeadResponse>> getAllLeads()
	{
		List<LeadResponse> allLeads = serviceInterface.getAllLeads();
		return ResponseEntity.ok(allLeads);
	}
	
	@GetMapping("/leads/admin/{id}")
	public ResponseEntity<LeadResponse> getLead(@PathVariable Long id)
	{
		LeadResponse leadById = serviceInterface.getLeadById(id);
		return ResponseEntity.ok(leadById);
	}
	
	@PatchMapping("/leads/admin/{id}/status")
	public String updateStatus(@PathVariable long id, @RequestBody String status)
	{
		String updateStatusById = serviceInterface.updateStatusById(id,status);
		return updateStatusById;
	}
}

