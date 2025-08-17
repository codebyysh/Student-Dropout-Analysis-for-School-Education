package com.yashGrp.StDrpAnlysis.Repository;


import com.yashGrp.StDrpAnlysis.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Custom finders future me add ho sakte hain (e.g., byGender, byAttendanceRateLessThan, etc.)
}

