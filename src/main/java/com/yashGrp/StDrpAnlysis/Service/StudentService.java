package com.yashGrp.StDrpAnlysis.Service;


import com.yashGrp.StDrpAnlysis.Entity.Student;
import com.yashGrp.StDrpAnlysis.Repository.StudentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repo;

    public Student create(@Valid Student s) {
        return repo.save(s);
    }

    public Student getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student update(Long id, @Valid Student s) {
        Student existing = getById(id);
        existing.setAge(s.getAge());
        existing.setGender(s.getGender());
        existing.setSocialStatus(s.getSocialStatus());
        existing.setAttendanceRate(s.getAttendanceRate());
        existing.setGradeAverage(s.getGradeAverage());
        existing.setBehaviorIncidents(s.getBehaviorIncidents());
        existing.setExtracurricularParticipation(s.getExtracurricularParticipation());
        existing.setSchoolSupportScore(s.getSchoolSupportScore());
        existing.setParentalEducationLevel(s.getParentalEducationLevel());
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new StudentNotFoundException(id);
        repo.deleteById(id);
    }

    public class StudentNotFoundException extends RuntimeException {
        public StudentNotFoundException(Long id) {
            super("Student not found: " + id);
        }
    }
}

