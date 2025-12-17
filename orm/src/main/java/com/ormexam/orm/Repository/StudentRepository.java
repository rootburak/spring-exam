package com.ormexam.orm.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ormexam.orm.Entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}
