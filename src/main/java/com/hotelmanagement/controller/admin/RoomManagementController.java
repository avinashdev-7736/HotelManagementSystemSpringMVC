package com.hotelmanagement.controller.admin;

import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.enums.RoomStatus;
import com.hotelmanagement.model.enums.RoomType;
import com.hotelmanagement.service.impl.RoomServiceImpl;
import com.hotelmanagement.service.interfaces.RoomService;
import com.hotelmanagement.util.ValidationUtil;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class RoomManagementController {

    private final RoomService roomService;

    public RoomManagementController() {
        roomService = new RoomServiceImpl();
    }

    @GetMapping("/admin/rooms")
    public String showRooms(
            @RequestParam(value="action",required = false)
            String action,
            @RequestParam(value="id",required = false)
            Long id,
            Model model) {

        if ("delete".equals(action)) {
            roomService.deleteRoom(id);
            return "redirect:/admin/rooms";
        }

        if ("edit".equals(action)) {
            Room editRoom = roomService.getRoomById(id);
            model.addAttribute("editRoom", editRoom);
        }

        List<Room> rooms = roomService.getAllRooms();
        model.addAttribute("rooms", rooms);
        return "admin/rooms";
    }

    @PostMapping("/admin/rooms")
    public String saveRoom(
            @RequestParam(value = "roomId", required = false)
            String roomId,
            @RequestParam("roomNumber")
            String roomNumber,
            @RequestParam("roomType")
            String roomType,
            @RequestParam("price")
            String price) {

        Room room;
        if (roomId != null && !roomId.isBlank()) {
            room = roomService.getRoomById(Long.parseLong(roomId));
        }
        else {
            room = new Room();
            room.setRoomStatus(RoomStatus.AVAILABLE);
        }

        if (!ValidationUtil.isValidRoomNumber(roomNumber)) {
            throw new IllegalArgumentException("Invalid room number (max 20 characters)");
        }

        room.setRoomNumber(roomNumber);
        room.setRoomType(RoomType.valueOf(roomType));
        BigDecimal roomPrice = new BigDecimal(price);

        if (!ValidationUtil.isValidPrice(roomPrice)) {
            throw new IllegalArgumentException("Room price must be greater than zero");
        }

        room.setPrice(roomPrice);
        if (room.getRoomId() == null) {
            roomService.createRoom(room);
        }
        else {
            roomService.updateRoom(room);
        }

        return "redirect:/admin/rooms";
    }
}