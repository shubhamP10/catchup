package com.example.catchup.service.impl;

import com.example.catchup.domain.Meetup;
import com.example.catchup.repository.MeetupRepository;
import com.example.catchup.service.MeetupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeetupServiceImpl implements MeetupService {
        @Autowired
        private MeetupRepository meetupRepository;

        @Override
        public Meetup createMeetup(Meetup meetup) {
            return meetupRepository.save(meetup);
        }

        @Override
        public List<Meetup> getAllMeetups() {
            return meetupRepository.findAll();
        }

}
