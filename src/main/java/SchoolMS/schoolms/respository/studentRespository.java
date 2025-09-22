package SchoolMS.schoolms.respository;

import SchoolMS.schoolms.Model.student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface studentRespository  extends JpaRepository<student,Long>

{
}
