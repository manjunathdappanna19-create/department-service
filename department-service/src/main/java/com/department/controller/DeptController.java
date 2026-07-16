package com.department.controller;

import com.department.model.DepartmentEntity;
import com.department.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/department")
@CrossOrigin(origins = "*")
public class DeptController {

    @Autowired
    private DepartmentService deptService;


    @GetMapping

    public ResponseEntity<List<DepartmentEntity>> getAllDept() {
        List<DepartmentEntity> ll = deptService.getAllDept();
        return ResponseEntity.ok(ll);

    }

    @PostMapping
    public ResponseEntity<DepartmentEntity> createDepartment(@RequestBody DepartmentEntity dept) {
        DepartmentEntity saved = deptService.saveDepartment(dept);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{deptName}")
    public List<DepartmentEntity> getDeptDetails(@PathVariable String deptName) {
        return deptService.getDepartmentDetailsByDeptName(deptName);

    }

    @DeleteMapping("/{id}")
    public void deleteDeptDetails(@PathVariable int deptId) {
        deptService.deleteDept(deptId);

    }

    @PutMapping("/{deptName}")
    public ResponseEntity<DepartmentEntity> updateDepartment(@PathVariable String deptName,@RequestBody DepartmentEntity dept) {
        List<DepartmentEntity> present =  deptService.getDepartmentDetailsByDeptName(deptName);
                    DepartmentEntity saved = deptService.saveDepartment(dept);
            return ResponseEntity.ok(saved);
        }


    @PutMapping("/{deptId}")
    public ResponseEntity<DepartmentEntity> updateDeptId(@PathVariable int deptId,@RequestBody DepartmentEntity dept) {
        DepartmentEntity present =  deptService.updateDepartment(deptId,dept);
        return ResponseEntity.ok(present);
    }

}


