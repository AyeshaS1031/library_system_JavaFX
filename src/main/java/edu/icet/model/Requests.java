package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Requests {
    private int requestId;
    private int rentalId;
    private int memberId;
    private int bookId;
    private String bookTitle;
    private LocalDateTime requestDate;
    private RequestStatus status;
}

