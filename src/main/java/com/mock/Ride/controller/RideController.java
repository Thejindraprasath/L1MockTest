package com.mock.Ride.controller;

import com.mock.Ride.model.RideResponse;
import com.mock.Ride.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    @Autowired
    RideService rideService;

    @GetMapping("/surge")
    public RideResponse getSurgeRides(){
        return rideService.getSurgeRides();
    }
}
