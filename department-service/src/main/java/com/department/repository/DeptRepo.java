package com.department.repository;


import com.department.model.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface DeptRepo extends JpaRepository<DepartmentEntity, Integer> {
  List<DepartmentEntity> getDepartmentDetailsByDeptName(String deptName);
 // List<DepartmentEntity> getDepartmentDetailsByDeptID(int deptId);



    // List<Department> findDepartmentById(int deptId);

   // List<DepartmentEntity> getAllDept();

}
