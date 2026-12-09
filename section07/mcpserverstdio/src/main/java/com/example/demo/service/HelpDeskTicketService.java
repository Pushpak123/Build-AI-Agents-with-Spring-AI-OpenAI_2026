package com.example.demo.service;

import com.example.demo.entity.HelpDeskTicket;
import com.example.demo.model.TicketRequest;
import com.example.demo.repository.HelpDeskTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HelpDeskTicketService {
    private final HelpDeskTicketRepository helpDeskTicketRepository;
    public HelpDeskTicket createTicket(TicketRequest ticketInput)
    {
        HelpDeskTicket helpDeskTicket=HelpDeskTicket.builder()
                .issue(ticketInput.issue())
                .username(ticketInput.username())
                .status("OPEN")
                .createdAt(LocalDateTime.now())
                .eta(LocalDateTime.now().plusDays(7))
                .build();
        return helpDeskTicketRepository.save(helpDeskTicket);

    }

    public List<HelpDeskTicket>getTicketsByUsername(String username)
    {
        return helpDeskTicketRepository.findByUsername(username);
    }


}
