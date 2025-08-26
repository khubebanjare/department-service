package org.khube.main.service;

import org.khube.main.dto.DepartmentCreateDto;
import org.khube.main.dto.DepartmentDto;

import java.util.List;
import java.util.Optional;

public interface DepartmentService {

    /**
     * Creates a new Department based on the provided DepartmentCreateDto.
     *
     * @param departmentCreateDto the DTO containing the details for the new Department
     * @return the created Department entity
     */
    DepartmentDto createDepartment(DepartmentCreateDto departmentCreateDto);

    /**
     * Fetches a Department by its ID.
     *
     * @param departmentId the ID of the Department to fetch
     * @return an Optional containing the DepartmentDto if found, or empty if not found
     */
    DepartmentDto fetchByDepartmentId(Long departmentId);

    /**
     * Fetches all Departments.
     *
     * @return a List of DepartmentDto containing all Departments
     */
    List<DepartmentDto> fetchAllDepartments();

}
