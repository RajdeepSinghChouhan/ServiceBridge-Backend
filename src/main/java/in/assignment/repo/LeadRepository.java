package in.assignment.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.assignment.entity.Lead;

public interface LeadRepository extends JpaRepository<Lead, Long> 
{
	
}
