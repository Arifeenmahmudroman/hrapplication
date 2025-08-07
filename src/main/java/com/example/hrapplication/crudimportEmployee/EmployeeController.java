package com.example.hrapplication.crudimportEmployee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.listAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id) {
        Employee emp = service.getById(id);
        return emp != null ? ResponseEntity.ok(emp) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee newEmp) {
        Employee emp = service.getById(id);
        if (emp != null) {
            newEmp.setId(id);
            return ResponseEntity.ok(service.save(newEmp));
        }
        return ResponseEntity.notFound().build();
    }

  /*  @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }*/
  @DeleteMapping("/{id}")
  public ResponseEntity<Map<String, String>> deleteEmployee(@PathVariable Long id) {
      service.deleteById(id);
      Map<String, String> response = new HashMap<>();
      response.put("message", "Employee with ID " + id + " deleted successfully");
      return ResponseEntity.ok(response);
  }

    @PostMapping("/import")
    public ResponseEntity<String> importXML(@RequestParam("file") MultipartFile file) {
        try {
            List<Employee> employees = XmlParser.parseEmployees(file.getInputStream());
            service.importFromXML(employees);
            return ResponseEntity.ok("Imported successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Import failed.");
        }
    }
}

