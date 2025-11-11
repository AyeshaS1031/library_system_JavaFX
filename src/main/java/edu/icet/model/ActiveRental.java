package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActiveRental {
    private int rentalID;
    private int bookID;
    private String title;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private RentalStatus status;

}
