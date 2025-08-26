package org.khube.main.repository;

import org.khube.main.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /**
     * Finds a Department by its departmentId.
     *
     * @param departmentId the departmentId to search for
     * @return an Optional containing the Department if found, or empty if not found
     */
    Optional<Department> findByDepartmentId(Long departmentId);
}
