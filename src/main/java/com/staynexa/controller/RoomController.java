package com.staynexa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.staynexa.entity.Room;
import com.staynexa.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
	
	private final RoomService roomService;
	
	public RoomController(RoomService roomService) {
		this.roomService = roomService;
	}
	
	// Create a new room
	@PostMapping
	public ResponseEntity<Room> saveRoom(@RequestBody Room room) {

	   

	    Room savedRoom = roomService.saveRoom(room);

	    return new ResponseEntity<>(savedRoom, HttpStatus.CREATED);
	}
	
	//Get all rooms
	@GetMapping
	public ResponseEntity<List<Room>> getAllRooms(){
		List<Room> rooms = roomService.getAllRooms();
		return ResponseEntity.ok(rooms);
	}
	
	//Get room by id
	@GetMapping("/{id}")
	public ResponseEntity<Room> getRoomById(@PathVariable Long id){
		Room room = roomService.getRoomById(id);
		return ResponseEntity.ok(room);
	}
	
	
	// Get all rooms by hotel ID
	@GetMapping("/hotel/{hotelId}")
	public ResponseEntity<Room> getRoomsByHotelId(
	        @PathVariable Long hotelId) {

	    Room rooms = roomService.getRoomById(hotelId);

	    return ResponseEntity.ok(rooms);
	}
	
	@GetMapping("/hotel/{hotelId}/number/{roomNumber}")
	public ResponseEntity<Room> getRoomByHotelIdAndRoomNumber(
	        @PathVariable Long hotelId,
	        @PathVariable String roomNumber) {

	    Room room = roomService.getRoomByHotelIdAndRoomNumber(
	            hotelId, roomNumber);

	    if (room == null) {
	        return ResponseEntity.notFound().build();
	    }

	    return ResponseEntity.ok(room);
	}
	
	//Get room by room type
	@GetMapping("/type/{roomType}")
	public ResponseEntity<List<Room>> getByRoomType(@PathVariable String roomType){
		List<Room> rooms = roomService.getByRoomType(roomType);
		return ResponseEntity.ok(rooms);
	}

	//Get room by room Status
	@GetMapping("/status/{status}")
	public ResponseEntity<List<Room>>getRoomByStatus(@PathVariable String status){
		List<Room> rooms = roomService.getRoomByStatus(status);
		return ResponseEntity.ok(rooms);
	}
	
	//update room
	@PutMapping("/{id}")
	public ResponseEntity<Room> updateRoom(@PathVariable Long id, @RequestBody Room room){
		Room updateRoom =roomService.updateRoom(id, room);
		return ResponseEntity.ok(updateRoom);
	}
	
	//Delete room
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteRoom(@PathVariable Long id){
		roomService.deleteRoom(id);
		return ResponseEntity.noContent().build();
	}
}
