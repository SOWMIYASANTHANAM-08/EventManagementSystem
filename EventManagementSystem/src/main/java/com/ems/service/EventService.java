package com.ems.service;

import com.ems.dao.*;

public class EventService {
    EventDAO eventDAO = new EventDAO();
    ParticipantDAO participantDAO = new ParticipantDAO();
    RegistrationDAO registrationDAO = new RegistrationDAO();

    public void createEvent(String name, String date, String location) {
        eventDAO.addEvent(name, date, location);
    }

    public void showEvents() {
        eventDAO.viewEvents();
    }

    public void addParticipant(String name, String email) {
        participantDAO.addParticipant(name, email);
    }

    public void registerParticipant(int eventId, int participantId) {
        registrationDAO.register(eventId, participantId);
    }
}