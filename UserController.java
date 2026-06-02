package com.example.ticket.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ticket.dto.TicketRequestDTO;
import com.example.ticket.dto.TicketResponseDTO;
import com.example.ticket.service.TicketService;

@RestController
@RequestMapping("/api/user")
public class UserController {
	 private final TicketService ticketService;

	    public UserController(TicketService ticketService) {
	        this.ticketService = ticketService;
	    }
	 // USER creates ticket
	    @PostMapping("/tickets")
	    public TicketResponseDTO createTicket(
	            @RequestBody TicketRequestDTO dto,
	            Authentication authentication) {

	        return ticketService.createTicket(dto, authentication.getName());
	    }
	    @GetMapping("/dashboard")
	    public List<TicketResponseDTO> viewMyTickets(Authentication authentication) {
	        return ticketService.getUserTickets(authentication.getName());
	    }
}

