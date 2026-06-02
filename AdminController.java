package com.example.ticket.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ticket.dto.TicketResponseDTO;
import com.example.ticket.enums.TicketStatus;
import com.example.ticket.service.TicketService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    
    private final TicketService ticketService;

    public AdminController(TicketService ticketService) {
        this.ticketService=ticketService;
    }

 // ADMIN: view all tickets
    @GetMapping("/tickets")
    public List<TicketResponseDTO> getAllTickets() {
        
		return ticketService.getAllTickets();
    }

    // ADMIN update ticket status
    
    @PutMapping("/tickets/{id}/status")
    public TicketResponseDTO updateStatus(
            @PathVariable Long id,
            @RequestParam TicketStatus status) {

        return ticketService.updateStatus(id, status);
    }
}
