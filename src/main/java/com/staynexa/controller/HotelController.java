
package com.staynexa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.staynexa.entity.Hotel;
import com.staynexa.service.HotelService;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelService hotelService;

    // Constructor Injection
    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    // 1. Add new hotel
    @PostMapping
    public ResponseEntity<Hotel> saveHotel(@RequestBody Hotel hotel) {

        Hotel savedHotel = hotelService.saveHotel(hotel);

        return new ResponseEntity<>(savedHotel, HttpStatus.CREATED);
    }

    // 2. Get all hotels
    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {

        List<Hotel> hotels = hotelService.getAllHotels();

        return ResponseEntity.ok(hotels);
    }

    // 3. Get hotel by ID
    @GetMapping("/{id}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable Long id) {

        Hotel hotel = hotelService.getHotelById(id);

        return ResponseEntity.ok(hotel);
    }

    // 4. Get hotel by email
    @GetMapping("/email/{email}")
    public ResponseEntity<Hotel> getHotelByEmail(
            @PathVariable String email) {

        Hotel hotel = hotelService.getHotelByEmail(email);

        if (hotel == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(hotel);
    }

    // 5. Get hotels by city
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Hotel>> getHotelsByCity(
            @PathVariable String city) {

        List<Hotel> hotels = hotelService.getHotelByCity(city);

        return ResponseEntity.ok(hotels);
    }

    // 6. Update hotel
    @PutMapping("/{id}")
    public ResponseEntity<Hotel> updateHotel(
            @PathVariable Long id,
            @RequestBody Hotel hotel) {

        Hotel updatedHotel = hotelService.updateHotel(id, hotel);

        return ResponseEntity.ok(updatedHotel);
    }

    // 7. Delete hotel (physical deletion)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long id) {

        hotelService.deleteHotel(id);

        return ResponseEntity.noContent().build();
    }

    // 8. Deactivate hotel (soft deletion)
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Hotel> deactivateHotel(
            @PathVariable Long id) {

        Hotel hotel = hotelService.deactivateHotel(id);

        return ResponseEntity.ok(hotel);
    }
}
