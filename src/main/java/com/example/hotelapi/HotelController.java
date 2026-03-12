
package com.example.hotelapi;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @GetMapping("/test")
    public String test(){
        return "Spring Boot is working";
    }

    @PostMapping("/add")
    public Hotel addHotel(){

        Hotel h = new Hotel();
        h.setHotelId(101);
        h.setName("Taj Hotel");
        h.setStatus("Available");
        h.setLocation("Hyderabad");
        h.setRating(4.5);

        return h;
    }
}
