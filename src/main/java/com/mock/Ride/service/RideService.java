package com.mock.Ride.service;

import com.mock.Ride.model.Ride;
import com.mock.Ride.model.RideResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {
    List<Ride> rides = List.of(
            new Ride(1, 200.0, true, 60),
            new Ride(2, 150.0, false, 40),
            new Ride(3, 300.0, true, 80)
    );

    public RideResponse getSurgeRides(){
        List<Ride> surgeList = rides.stream()
                .filter(ride -> ride.isPeakTime() && ride.getDemand() > 50)
                .map(r -> new Ride(
                        r.getId(),
                        r.getFare() * 1.25,
                        r.isPeakTime(),
                        r.getDemand()
                ))
                .toList();

        RideResponse rideResponse = new RideResponse();
        rideResponse.setTotalRides(surgeList.size());
        rideResponse.setTotalFare(
                surgeList.stream()
                        .map(Ride::getFare)
                        .reduce(0.0, Double::sum)
        );
        rideResponse.setSurgeRides(surgeList);

        return rideResponse;
    }
}
