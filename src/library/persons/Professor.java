package library.persons;

public class Professor extends Reader {
    protected String department;

    public Professor(String name, String surname, String readerTicket, String department) {
        super(name, surname, readerTicket);
        this.department = department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDepartment() {return department;}

    @Override
    public boolean matches(String query) {
        return super.matches(query) || department.toLowerCase().contains(query.toLowerCase());
    }

    public String toString() {
        return "Преподаватель: " + super.toString() + ", кафедра: " + department;
    }
}
