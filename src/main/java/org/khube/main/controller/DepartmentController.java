package org.khube.main.controller;

import jakarta.validation.Valid;
import org.khube.main.dto.DepartmentCreateDto;
import org.khube.main.dto.DepartmentDto;
import org.khube.main.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    /**
     * Creates a new department.
     *
     * @param departmentDto the department data to be created
     * @return ResponseEntity with the created DepartmentDto and HTTP status
     */
    @PostMapping("/create")
    public ResponseEntity<DepartmentDto> createDepartment(@Valid @RequestBody DepartmentCreateDto departmentDto) {
        if (departmentDto == null) {
            throw new IllegalArgumentException("Department must not be null");
        }
        DepartmentDto createdDepartment = departmentService.createDepartment(departmentDto);
        return new ResponseEntity<>(createdDepartment, HttpStatus.CREATED);
    }

    /**
     * Fetches a department by its ID.
     *
     * @param departmentId the ID of the department to fetch
     * @return ResponseEntity with the DepartmentDto and HTTP status
     */
    @GetMapping("/fetch/{departmentId}")
    public ResponseEntity<DepartmentDto> fetchDepartmentById(@PathVariable("departmentId") Long departmentId) {
        if (departmentId == null) {
            throw new IllegalArgumentException("Department ID must not be null");
        }
        DepartmentDto departmentDto = departmentService.fetchByDepartmentId(departmentId);
        return new ResponseEntity<>(departmentDto, HttpStatus.OK);
    }

    /**
     * Fetches all departments.
     *
     * @return ResponseEntity with a list of DepartmentDto and HTTP status
     */
    @GetMapping("/fetch/all")
    public ResponseEntity<List<DepartmentDto>> fetchAllDepartments() {
        List<DepartmentDto> departmentDtos = departmentService.fetchAllDepartments();
        return new ResponseEntity<>(departmentDtos, HttpStatus.OK);
    }
}
