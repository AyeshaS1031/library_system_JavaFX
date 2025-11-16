package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RentalTable { // created for UI purpose
    private int rentalId;
    private int memberId;
    private int bookId;
    private String title;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private RentalStatus status;
}
