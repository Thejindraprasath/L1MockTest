package com.mock.Ride.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RideResponse {
    private int totalRides;
    private double totalFare;
    private List<Ride> surgeRides;
}
