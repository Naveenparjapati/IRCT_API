package Navi.examplel.hyhy.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import Navi.examplel.hyhy.binding.Ticket;

public interface TicketReository extends JpaRepository<Ticket, Integer> {

}
