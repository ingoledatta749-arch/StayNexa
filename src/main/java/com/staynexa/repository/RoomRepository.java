
package com.staynexa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.staynexa.entity.Room;


public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelId(Long hotelId);

    Room findByHotelIdAndRoomNumber(Long hotelId, String roomNumber);

    List<Room> findByRoomType(String roomType);

    List<Room> findByStatus(String status);
}
