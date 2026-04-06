package com.alumni.service;

import com.alumni.model.Alumni;
import com.alumni.model.Event;
import com.alumni.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PortalService {
    private final Map<Long, Alumni> alumniMap = new LinkedHashMap<>();
    private final Map<Long, Student> studentMap = new LinkedHashMap<>();
    private final Map<Long, Event> eventMap = new LinkedHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public PortalService() {
        addAlumni(new Alumni(null, "Rahul Sharma", "Computer Science", 2018, "rahul@example.com"));
        addStudent(new Student(null, "Aisha Khan", "aisha@example.com", "password", "Computer Science", 2024));
        addEvent(new Event(null, "Alumni Meet 2026", "2026-05-10", "College Auditorium", "Annual alumni meetup for networking."));
    }

    public final List<Alumni> getAllAlumni() {
        return new ArrayList<>(alumniMap.values());
    }

    public final List<Student> getAllStudents() {
        return new ArrayList<>(studentMap.values());
    }

    public final List<Event> getAllEvents() {
        return new ArrayList<>(eventMap.values());
    }

    public final Alumni addAlumni(Alumni alumni) {
        alumni.setId(nextId.getAndIncrement());
        alumniMap.put(alumni.getId(), alumni);
        return alumni;
    }

    public final Student addStudent(Student student) {
        student.setId(nextId.getAndIncrement());
        studentMap.put(student.getId(), student);
        return student;
    }

    public final Event addEvent(Event event) {
        event.setId(nextId.getAndIncrement());
        eventMap.put(event.getId(), event);
        return event;
    }

    public Optional<Student> findStudentByEmail(String email) {
        return studentMap.values().stream()
                .filter(student -> student.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public boolean authenticateStudent(String email, String password) {
        return findStudentByEmail(email)
                .map(student -> student.getPassword().equals(password))
                .orElse(false);
    }
}
