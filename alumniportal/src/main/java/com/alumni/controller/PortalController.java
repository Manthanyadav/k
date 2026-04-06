package com.alumni.controller;
import com.alumni.dto.ApiResponse;
import com.alumni.dto.LoginRequest;
import com.alumni.dto.RegistrationRequest;
import com.alumni.model.Alumni;
import com.alumni.model.Event;
import com.alumni.model.Student;
import com.alumni.service.PortalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PortalController {

    private final PortalService portalService;

    public PortalController(PortalService portalService) {
        this.portalService = portalService;
    }

    @GetMapping("/alumni")
    public List<Alumni> getAlumni() {
        return portalService.getAllAlumni();
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return portalService.getAllStudents();
    }

    @GetMapping("/events")
    public List<Event> getEvents() {
        return portalService.getAllEvents();
    }

    @PostMapping("/admin/alumni")
    public Alumni createAlumni(@RequestBody Alumni alumni) {
        return portalService.addAlumni(alumni);
    }

    @PostMapping("/admin/students")
    public Student createStudent(@RequestBody Student student) {
        return portalService.addStudent(student);
    }

    @PostMapping("/admin/events")
    public Event createEvent(@RequestBody Event event) {
        return portalService.addEvent(event);
    }

    @PostMapping("/auth/register")
    public ResponseEntity<ApiResponse> register(@RequestBody RegistrationRequest request) {
        if (portalService.findStudentByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Email already registered."));
        }

        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPassword(request.getPassword());
        student.setCourse(request.getCourse());
        student.setYear(request.getYear());
        portalService.addStudent(student);

        return ResponseEntity.ok(new ApiResponse(true, "Registration successful."));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest loginRequest) {
        if ("admin".equalsIgnoreCase(loginRequest.getUsername())
                && "admin123".equals(loginRequest.getPassword())) {
            return ResponseEntity.ok(new ApiResponse(true, "Admin login successful."));
        }

        if (portalService.authenticateStudent(loginRequest.getUsername(), loginRequest.getPassword())) {
            return ResponseEntity.ok(new ApiResponse(true, "Student login successful."));
        }

        return ResponseEntity.status(401).body(new ApiResponse(false, "Invalid credentials."));
    }
}
