package com.crrs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.UUID;

import com.crrs.constant.ReservationStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private UUID id;
    private UUID roomId;
    private String userEmail;
    private Date startDate;
    private Date endDate;
    private ReservationStatus status;
}
