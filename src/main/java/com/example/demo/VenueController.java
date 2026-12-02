package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VenueController {
    private final VenueRepositary venueRepositary;

    public  VenueController(VenueRepositary venueRepositary) {
        this.venueRepositary = venueRepositary;
    }

    @PostMapping("/venues")
    public Venue create(@RequestParam String name,
                        @RequestParam String city,
                        @RequestParam(value = "address", required = false) String address) {
        return venueRepositary.save(new Venue(name, city, address));
    }

    @GetMapping("/venues")
    public List<Venue> list() {
        return venueRepositary.findAll();
    }
}
