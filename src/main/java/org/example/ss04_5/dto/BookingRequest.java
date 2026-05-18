package org.example.ss04_5.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    private Long tripId;
    private String passengerName;
    private String phone;
}
