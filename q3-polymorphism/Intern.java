// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 3: Polymorphism

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0); // fixed stipend passed to the parent
    }

    @Override
    public String getRole() { return "Intern"; }
}
