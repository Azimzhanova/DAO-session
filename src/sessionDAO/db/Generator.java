package sessionDAO.db;

public class Generator {


    public static Long groupId = 0L;
    public static Long studentId = 0L;

    public static Long genGroupId(){
        return ++groupId;
    }
    public static Long genStudentId(){
        return ++studentId;
    }
}
