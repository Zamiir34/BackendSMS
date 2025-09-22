package SchoolMS.schoolms.exception;

public class studentNotFoundException extends RuntimeException {
    public studentNotFoundException(Long id){
        super("could not found the student with id"+id);
    }

}
