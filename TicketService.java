package com.example.ticket.service;

import com.example.ticket.dto.TicketRequestDTO;
import com.example.ticket.dto.TicketResponseDTO;
import com.example.ticket.entity.Ticket;
import com.example.ticket.enums.Role;
import com.example.ticket.enums.TicketStatus;
import com.example.ticket.repository.TicketRepository;
import com.example.ticket.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketService {

    private final TicketRepository repo;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public TicketService(TicketRepository repo,
                         UserRepository userRepository,
                         EmailService emailService) {
        this.repo = repo;
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

   

    // USER: create ticket
    public TicketResponseDTO createTicket(TicketRequestDTO dto, String username) {

        Ticket ticket = new Ticket();
        ticket.setSubject(dto.subject);
        ticket.setDescription(dto.description);
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setCreatedBy(username);

        Ticket saved = repo.save(ticket);

        // Send email on ticket creation
        String userEmail = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"))
                .getEmail();

        emailService.sendEmail(
                userEmail,
                "Ticket Created",
                "Your ticket #" + saved.getId() + " has been created successfully."
        );
        
        String adminEmail = userRepository.findByRole(Role.ADMIN)
                .orElseThrow(() -> new RuntimeException("Admin not found"))
                .getEmail();

        emailService.sendEmail(
                adminEmail,
                "New Ticket Created",
                "New ticket created by " + username +
                        "\nTicket ID: " + saved.getId() +
                        "\nSubject: " + saved.getSubject()
        );


        return mapToDTO(saved);
    }

    // USER: view only their tickets
    public List<TicketResponseDTO> getUserTickets(String username) {
        return repo.findByCreatedBy(username)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    /* ================= ADMIN FUNCTIONS ================= */

    // ADMIN: view all tickets
    public List<TicketResponseDTO> getAllTickets() {
        return repo.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ADMIN: update ticket status
    public TicketResponseDTO updateStatus(Long ticketId, TicketStatus status) {

        Ticket ticket = repo.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setStatus(status);
        Ticket updated = repo.save(ticket);

        // Send email on status update
        String userEmail = userRepository.findByUsername(ticket.getCreatedBy())
                .orElseThrow(() -> new RuntimeException("User not found"))
                .getEmail();

        emailService.sendEmail(
                userEmail,
                "Ticket Status Updated",
                "Your ticket #" + updated.getId() +
                        " status has been updated to " + updated.getStatus()
        );

        return mapToDTO(updated);
    }

    /* ================= MAPPER ================= */

    private TicketResponseDTO mapToDTO(Ticket ticket) {
        TicketResponseDTO dto = new TicketResponseDTO();
        dto.id = ticket.getId();
        dto.subject = ticket.getSubject();
        dto.description = ticket.getDescription();
        dto.status = ticket.getStatus();
        dto.createdBy=ticket.getCreatedBy();
        return dto;
    }
}
