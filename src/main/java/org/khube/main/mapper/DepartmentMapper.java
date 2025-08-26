package org.khube.main.mapper;

import org.khube.main.dto.DepartmentCreateDto;
import org.khube.main.dto.DepartmentDto;
import org.khube.main.entity.Department;

public class DepartmentMapper {

    private DepartmentMapper() {
        // Private constructor to prevent instantiation
    }

    /**
     * Maps DepartmentDto to Department entity.
     *
     * @param departmentDto the DTO to map
     * @return the mapped Department entity
     */
    public static Department mapToEntity(DepartmentCreateDto departmentDto) {
        if (departmentDto == null) {
            return null;
        }

        Department department = new Department();
        department.setDepartmentName(departmentDto.getDepartmentName());
        department.setLocation(departmentDto.getLocation());
        department.setNumberOfEmployees(departmentDto.getNumberOfEmployees());
        department.setContactNumber(departmentDto.getContactNumber());
        department.setEmail(departmentDto.getEmail());
        department.setDescription(departmentDto.getDescription());
        return department;
    }

    /**
     * Updates an existing Department entity with values from DepartmentDto.
     *
     * @param dto the DTO containing new values
     * @param entity the existing Department entity to update
     */
    public static void mapToUpdateEntity(DepartmentDto dto, Department entity) {
        if (dto == null || entity == null) return;

        if (dto.getDepartmentName() != null) entity.setDepartmentName(dto.getDepartmentName());
        if (dto.getLocation() != null) entity.setLocation(dto.getLocation());
        if (dto.getNumberOfEmployees() != null) entity.setNumberOfEmployees(dto.getNumberOfEmployees());
        if (dto.getContactNumber() != null) entity.setContactNumber(dto.getContactNumber());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
    }

    /**
     * Maps Department entity to DepartmentDto.
     *
     * @param department the entity to map
     * @return the mapped DepartmentDto
     */
    public static DepartmentDto mapToDto(Department department) {
        if (department == null) {
            return null;
        }

        DepartmentDto departmentDto = new DepartmentDto();
        departmentDto.setDepartmentId(department.getDepartmentId());
        departmentDto.setDepartmentName(department.getDepartmentName());
        departmentDto.setLocation(department.getLocation());
        departmentDto.setNumberOfEmployees(department.getNumberOfEmployees());
        departmentDto.setContactNumber(department.getContactNumber());
        departmentDto.setEmail(department.getEmail());
        departmentDto.setDescription(department.getDescription());
        return departmentDto;
    }
}
