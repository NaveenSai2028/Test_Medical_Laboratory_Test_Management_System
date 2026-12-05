package com.example.demo.Controller;

import com.example.demo.Model.LaboratoryTest;
import com.example.demo.service.LaboratoryTestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/laboratory-tests")
public class LaboratoryTestController {

    private final LaboratoryTestService service;

    public LaboratoryTestController(LaboratoryTestService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> addTest(@RequestBody LaboratoryTest test) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.addTest(test));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<LaboratoryTest> getAllTests() {
        return service.getAllTests();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTestById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getTestById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTest(@PathVariable Long id, @RequestBody LaboratoryTest test) {
        try {
            return ResponseEntity.ok(service.updateTest(id, test));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTest(@PathVariable Long id) {
        try {
            service.deleteTest(id);
            return ResponseEntity.ok("Laboratory test deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
