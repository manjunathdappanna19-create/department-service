package com.department.model;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import lombok.Data;


    @Entity
    @Data
    @Table(name = "departments")
    public class DepartmentEntity {
        @Id
        @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
        int deptId;

        @Column(name = "dept_name")
        String deptName;

        @Column(name = "dept_location")
        String deptLocation;

    }

