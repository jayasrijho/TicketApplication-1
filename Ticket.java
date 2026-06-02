package com.example.ticket.entity;

import com.example.ticket.enums.TicketStatus;
import jakarta.persistence.*;

@Entity
@Table(name="tickets")
public class Ticket {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String subject;
@Column(length=500)
private String description;

@Enumerated(EnumType.STRING)
private TicketStatus status;
private String createdBy;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getSubject() {
	return subject;
}

public void setSubject(String subject) {
	this.subject = subject;
}

public String getDescription() {
	return description;
}

public void setDescription(String description) {
	this.description = description;
}

public TicketStatus getStatus() {
	return status;
}

public void setStatus(TicketStatus status) {
	this.status = status;
}

public String getCreatedBy() {
	return createdBy;
}

public void setCreatedBy(String createdBy) {
	this.createdBy = createdBy;
}

}
