package Navi.examplel.hyhy.Servicee;

import java.util.List;

import Navi.examplel.hyhy.binding.Passenger;
import Navi.examplel.hyhy.binding.Ticket;


public interface TicketService {
   
	public Ticket bookTicket(Passenger passenger);
	public Ticket getTicket(Integer ticketId);
	public List<Ticket> getTickets();
	
	
}
