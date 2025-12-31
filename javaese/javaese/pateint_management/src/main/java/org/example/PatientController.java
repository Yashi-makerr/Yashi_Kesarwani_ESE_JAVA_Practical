package org.example;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/contacts")
public class PatientController {

    private List<Patient> patients = new ArrayList<>();
    @PostMapping
    public String addPatient(@RequestBody Patient patient) {
        patients.add(patient);
        return "Contact added successfully";
    }


    @GetMapping
    public List<Patient> getAllPatients() {
        return patients;
    }


    @GetMapping("/search")
    public Patient getPatientById(@RequestParam int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }


    @PutMapping("/{id}")
    public String updatePatient(@PathVariable int id, @RequestBody Patient updatedPatient) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                p.setName(updatedPatient.getName());
                p.setDisease(updatedPatient.getDisease());
                return "Contact updated successfully";
            }
        }
        return "Contact not found";
    }


    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable int id) {
        patients.removeIf(p -> p.getId() == id);
        return "Contact deleted successfully";
    }
}
