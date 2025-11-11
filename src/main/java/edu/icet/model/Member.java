package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Member {
    private int memberId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String password;
    private LocalDate membershipDate;
    private LocalDate membershipExpiryDate;
}
