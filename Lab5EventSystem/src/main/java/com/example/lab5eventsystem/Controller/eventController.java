package com.example.lab5eventsystem.Controller;

import com.example.lab5eventsystem.API.ApiResponse;
import com.example.lab5eventsystem.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class eventController {


    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Event> getEvent() {

        return events;
    }


    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event) {

        events.add(event);

        return new ApiResponse("Event added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateEvent(@PathVariable int index, @RequestBody Event event) {
        events.set(index, event);

        return new ApiResponse("Event updated successfully");

    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index) {
        events.remove(index);

        return new ApiResponse("Event deleted successfully");
    }



    // extra end point


    @PutMapping("/update/capacity/{index}/{capacity}")
    public ApiResponse changeCapacity(@PathVariable int index, @PathVariable int capacity) {

        events.get(index).setCapacity(capacity);
        return new ApiResponse("Capacity updated successfully");

    }



    @GetMapping("/get-event-by-id/{ID}")
    public Event getByID(@PathVariable String ID){

        for (int i=0; i<events.size();i++){
            if (events.get(i).getID().equalsIgnoreCase(ID)){
                return events.get(i);
            }
        }

        return null;
    }




}
