package umg.edu.catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import umg.edu.catalogo.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

}
