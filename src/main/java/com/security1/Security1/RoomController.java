package com.security1.Security1;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    @PostMapping
    public String addRoom(){
        return "Room Added";
    }

    @GetMapping("/{id}")
    public String getRoomById(@PathVariable Long id){
        return "Room Fetched for id: "+ id;
    }

    @GetMapping
    public String getRooms(){
        return "All rooms";
    }
}
