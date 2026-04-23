package com.example.catchup.controller;

import com.example.catchup.domain.Meetup;
import com.example.catchup.service.MeetupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/meetups")
public class MeetupController {

    @Autowired
    private MeetupService meetupService;

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Meetup create(@RequestBody Meetup meetup) {
        return meetupService.createMeetup(meetup);
    }

    @GetMapping("/all")
    public List<Meetup> getAll() {
        return meetupService.getAllMeetups();
    }
}