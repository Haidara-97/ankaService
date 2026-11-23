package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutSession;

import java.time.LocalDateTime;

public class DTOResponseSessionDiscussion {
    private Long idSession;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private StatutSession statutSession;
    private Long idPrestation;
    private Long idDiscussion;
}
