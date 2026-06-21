package library.persons;

public class Student extends Reader {
    protected String studentId;

    public Student(String name, String surname, String readerTicket, String studentId) {
        super(name, surname, readerTicket);
        this.studentId = studentId;
    }

    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getStudentId() { return studentId; }

    @Override
    public boolean matches(String query) {
        return super.matches(query) || studentId.toLowerCase().contains(query.toLowerCase());
    }

    @Override
    public String toString() {
        return "Студент: " + super.toString() + ", номер студента: " + studentId;
    }
}
