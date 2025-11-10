package umg.edu.catalogo.service;

import org.springframework.stereotype.Service;
import umg.edu.catalogo.model.Ticket;
import umg.edu.catalogo.repository.TicketRepository;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public List<Ticket> listar() {
        return repository.findAll();
    }

    public Ticket getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // ✅ ESTE ES EL QUE TE FALTA
    public Ticket save(Ticket ticket) {
        return repository.save(ticket);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
