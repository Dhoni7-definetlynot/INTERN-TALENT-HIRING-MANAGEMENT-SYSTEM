package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private List<Department> departmentList = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public Department addDepartment(Department department) {
        department.setId(idCounter++);
        departmentList.add(department);
        return department;
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentList;
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentList.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Department updateDepartment(Long id, Department department) {
        Department existing = getDepartmentById(id);
        if (existing != null) {
            existing.setDepartmentName(department.getDepartmentName());
            existing.setContactEmail(department.getContactEmail());
            existing.setContactPhone(department.getContactPhone());
        }
        return existing;
    }

    @Override
    public Page<Department> getDepartmentsWithPagination(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        return new PageImpl<>(departmentList, pageable, departmentList.size());
    }
}
