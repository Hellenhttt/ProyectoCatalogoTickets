package umg.edu.catalogo.controller;

import org.springframework.web.bind.annotation.*;
import umg.edu.catalogo.model.Ticket;
import umg.edu.catalogo.service.TicketService;
import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ticket> listarTickets() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Ticket obtenerTicketPorId(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Ticket guardarTicket(@RequestBody Ticket ticket) {
        return service.save(ticket);
    }
}