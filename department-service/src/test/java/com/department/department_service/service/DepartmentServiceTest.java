package com.department.department_service.service;

import com.department.model.DepartmentEntity;
import com.department.repository.DeptRepo;
import com.department.service.DepartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import org.mockito.Mock;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {
    @Mock
    private DeptRepo deptRepo;

    @InjectMocks
    private DepartmentService departmentService;

    private DepartmentEntity departmentEntity;

    @BeforeEach
    void setUp(){
        departmentEntity = new DepartmentEntity();
        departmentEntity.setDeptId(1);
        departmentEntity.setDeptName("IT");
        departmentEntity.setDeptLocation("Bangalore");
    }

    @Test
    void getDepartmentDetailsByIdTest(){
        when(deptRepo.findById(1)).thenReturn(Optional.of(departmentEntity)) ;

        Optional<DepartmentEntity> result = departmentService.getDepartmentDetailsById(1);
        assertTrue(result.isPresent());
        assertEquals("IT",result.get().getDeptName());
        verify(deptRepo,times(1)).findById(1);

    }

    @Test
    void getDepartmentDetailsByNameTest(){
        when(deptRepo.getDepartmentDetailsByDeptName("IT")).thenReturn(List.of(departmentEntity));
        List<DepartmentEntity> result = departmentService.getDepartmentDetailsByDeptName("IT");

        assertTrue(!result.isEmpty());
        assertEquals("IT",result.get(0).getDeptName());
        verify(deptRepo,times(1)).getDepartmentDetailsByDeptName("IT");
    }

    @Test
    void saveDepartmentTest(){
        when(deptRepo.save(departmentEntity)).thenReturn(departmentEntity);
        DepartmentEntity result = departmentService.saveDepartment(departmentEntity);

        assertNotNull(result);
        assertEquals("IT",result.getDeptName());

        verify(deptRepo,times(1)).save(departmentEntity);

    }

    @Test
    void deleteDepartmentTest(){

        departmentService.deleteDept(1);
        verify(deptRepo,times(1)).deleteById(1);
    }

    @Test
    void getDetailsByIdDetailsError(){
        DepartmentEntity invalid = new DepartmentEntity();
        invalid.setDeptLocation("Bangalore");

        assertThrows(IllegalArgumentException.class, ()->departmentService.saveDepartment(invalid));
        verify(deptRepo,never()).findById(1);
    }
}
