package SchoolMS.schoolms.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class student {
    @Id
    @GeneratedValue
    private long id;
    private String name;
    private String email;
    private String address;
    private String PhoneNo;


}
