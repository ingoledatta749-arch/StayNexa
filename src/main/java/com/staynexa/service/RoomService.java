package com.staynexa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.staynexa.entity.Room;
import com.staynexa.repository.RoomRepository;

@Service
public class RoomService {
	
	private final RoomRepository roomRepository;
	
	// Constructor Injection
	public RoomService(RoomRepository roomRepository) {
		this.roomRepository = roomRepository;
	}
	
	// Save a new room
	public Room saveRoom(Room room) {
		return roomRepository.save(room);
	}
	
	//Get all rooms
	public List<Room> getAllRooms() {
		return roomRepository.findAll();
	}
	
	//Get room by id
	public Room getRoomById(Long id) {
		return roomRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Room not found with ID: "+id));
	}
	
	//Get room by hotelId and roomNumber
	public List<Room> getRoomByHotelId(Long hotelId) {
		return roomRepository.findByHotelId(hotelId);
	}
	
	// Get room by hotel ID and room number
	public Room getRoomByHotelIdAndRoomNumber(
	        Long hotelId, String roomNumber) {

	    return roomRepository.findByHotelIdAndRoomNumber(
	            hotelId, roomNumber);
	}
	
	//Get room by room type
	public List<Room> getByRoomType(String roomType) {
		return roomRepository.findByRoomType(roomType);
	}
	
	//Get room by status
	public List<Room> getRoomByStatus(String status) {
		return roomRepository.findByStatus(status);
	}
	
	//update rooms
	// Update room
	public Room updateRoom(Long id, Room updatedRoom) {

	    Room existingRoom = getRoomById(id);

	    existingRoom.setHotelId(updatedRoom.getHotelId());
	    existingRoom.setRoomNumber(updatedRoom.getRoomNumber());
	    existingRoom.setRoomType(updatedRoom.getRoomType());
	    existingRoom.setPricePerNight(updatedRoom.getPricePerNight());
	    existingRoom.setCapacity(updatedRoom.getCapacity());
	    existingRoom.setStatus(updatedRoom.getStatus());

	    return roomRepository.save(existingRoom);
	}
	
	//Delete room
	public void deleteRoom(Long id) {
		Room room = getRoomById(id);
		roomRepository.delete(room);
	}
}
