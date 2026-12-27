
package com.staynexa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.staynexa.entity.Hotel;
import com.staynexa.repository.HotelRepository;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    // Constructor injection
    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    // Save hotel
    public Hotel saveHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    // Get all hotels
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    // Get hotel by ID
    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Hotel not found with ID: " + id));
    }

    // Get hotel by email
    public Hotel getHotelByEmail(String email) {
        return hotelRepository.findByEmail(email);
    }

    // Get hotels by city
    public List<Hotel> getHotelByCity(String city) {
        return hotelRepository.findByCity(city);
    }

    // Update hotel
    public Hotel updateHotel(Long id, Hotel updatedHotel) {

        Hotel existingHotel = getHotelById(id);

        existingHotel.setHotelName(updatedHotel.getHotelName());
        existingHotel.setAddress(updatedHotel.getAddress());
        existingHotel.setCity(updatedHotel.getCity());
        existingHotel.setState(updatedHotel.getState());
        existingHotel.setPhone(updatedHotel.getPhone());
        existingHotel.setEmail(updatedHotel.getEmail());
        existingHotel.setDescription(updatedHotel.getDescription());
        existingHotel.setStatus(updatedHotel.getStatus());

        return hotelRepository.save(existingHotel);
    }

    // Delete hotel (physical deletion)
    public void deleteHotel(Long id) {
        Hotel hotel = getHotelById(id);
        hotelRepository.delete(hotel);
    }

    // Deactivate hotel (soft deletion)
    public Hotel deactivateHotel(Long id) {

        Hotel hotel = getHotelById(id);

        hotel.setStatus("INACTIVE");

        return hotelRepository.save(hotel);
    }
}
