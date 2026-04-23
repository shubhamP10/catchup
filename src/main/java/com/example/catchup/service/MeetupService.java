package com.example.catchup.service;

import com.example.catchup.domain.Meetup;

import java.util.List;

public interface MeetupService {
    public Meetup createMeetup(Meetup meetup);

    public List<Meetup> getAllMeetups();
}
