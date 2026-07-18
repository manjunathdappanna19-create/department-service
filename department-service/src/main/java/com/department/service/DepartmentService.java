package com.department.service;

import com.department.model.DepartmentEntity;
import com.department.repository.DeptRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    @Autowired
    DeptRepo deptRepo;

    public Optional<DepartmentEntity> getDepartmentDetailsById(int deptId){
        return deptRepo.findById(deptId);
    }


    public List<DepartmentEntity> getDepartmentDetailsByDeptName(String deptName) {
        return deptRepo.getDepartmentDetailsByDeptName(deptName);
    }

    public DepartmentEntity saveDepartment(DepartmentEntity department) {
        if (department.getDeptName() == null || department.getDeptLocation() == null) {
            throw new IllegalArgumentException("Department name and location cannot be null");
        }
        return deptRepo.save(department);
    }

    public List<DepartmentEntity> getAllDept() {
        return deptRepo.findAll();
    }

    public void deleteDept(int deptId) {
        deptRepo.deleteById(deptId);
    }

    public DepartmentEntity updateDepartment(int deptId, DepartmentEntity newDetails) {
        DepartmentEntity department = deptRepo.findById(deptId)
                .orElseThrow(() -> new IllegalArgumentException("Department not found with ID: " + deptId));

        department.setDeptName(newDetails.getDeptName());
        department.setDeptLocation(newDetails.getDeptLocation());

        return deptRepo.save(department);
    }


}
