package org.khube.main.service.impl;

import org.khube.main.dto.DepartmentCreateDto;
import org.khube.main.dto.DepartmentDto;
import org.khube.main.entity.Department;
import org.khube.main.exception.DepartmentAlreadyExistsException;
import org.khube.main.exception.DepartmentNotFoundException;
import org.khube.main.mapper.DepartmentMapper;
import org.khube.main.repository.DepartmentRepository;
import org.khube.main.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    /**
     * Creates a new Department based on the provided DepartmentCreateDto.
     *
     * @param departmentCreateDto the DTO containing the details for the new Department
     * @return the created Department entity
     */
    @Override
    public DepartmentDto createDepartment(DepartmentCreateDto departmentCreateDto) {

        if (departmentCreateDto == null) {
            throw new IllegalArgumentException("Department must not be null");
        }
        Department dept = DepartmentMapper.mapToEntity(departmentCreateDto);

        departmentRepository.findByDepartmentId(dept.getDepartmentId())
                .ifPresent(existingDepartment -> {
                    throw new DepartmentAlreadyExistsException("Department with ID " + dept.getDepartmentId() + " already exists");
                });
        Department department = departmentRepository.save(DepartmentMapper.mapToEntity(departmentCreateDto));
        return DepartmentMapper.mapToDto(department);
    }

    /**
     * Fetches a Department by its ID.
     *
     * @param departmentId the ID of the Department to fetch
     * @return an Optional containing the DepartmentDto if found, or empty if not found
     */
    @Override
    public DepartmentDto fetchByDepartmentId(Long departmentId) {
        return departmentRepository.findByDepartmentId(departmentId)
                .map(DepartmentMapper::mapToDto)
                .orElseThrow(() -> new DepartmentNotFoundException("Department with ID " + departmentId + " not found"));
    }

    /**
     * Fetches all Departments.
     *
     * @return a List of DepartmentDto containing all Departments
     */
    @Override
    public List<DepartmentDto> fetchAllDepartments() {
        return departmentRepository
                .findAll()
                .stream()
                .map(DepartmentMapper::mapToDto)
                .toList();
    }
}
