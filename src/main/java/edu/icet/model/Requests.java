package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Requests {
    private int requestId;
    private int memberId;
    private int bookId;
    private int available_qty;
    private LocalDate requestDate;
    private RequestStatus status;
    private String requestType;
}

