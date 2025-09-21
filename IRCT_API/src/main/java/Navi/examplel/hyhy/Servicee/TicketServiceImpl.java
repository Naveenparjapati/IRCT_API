package Navi.examplel.hyhy.Servicee;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Navi.examplel.hyhy.Repo.TicketReository;
import Navi.examplel.hyhy.binding.Passenger;
import Navi.examplel.hyhy.binding.Ticket;

@Service
public class TicketServiceImpl implements TicketService {

	@Autowired
	TicketReository repo;
	
	@Override
	public Ticket bookTicket(Passenger passenger) {
	
		Ticket t=new Ticket();
		BeanUtils.copyProperties(passenger, t);
		
		t.setTicketStatus("CONFERMED");
		
		
		Ticket saveTicket=repo.save(t);
		
		return saveTicket;
		
	}
 
	@Override
	public Ticket getTicket(Integer ticketId) {
		return repo.findById(ticketId).orElseThrow();
		
	}

	@Override
	public List<Ticket> getTickets() {
	 return	repo.findAll();
		
	}

}
