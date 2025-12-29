package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.Instructor;

public interface InstructorService {

    Instructor addInstructor(Instructor instructor);

    List<Instructor> getAllInstructors();

    Instructor getInstructorById(Long id);

    Instructor updateInstructor(Long id, Instructor instructor);

    // DAY 9
    Page<Instructor> getInstructorsWithPagination(Pageable pageable);
}
