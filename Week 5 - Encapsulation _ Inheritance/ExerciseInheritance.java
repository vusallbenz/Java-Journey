public class ExerciseInheritance {
    public static void main(String[] args) {
        PhdStudent pStud = new PhdStudent("Vusal", "Mammadov", "male" , "aabbcc", "A", "Engineering");
        PhdStudent pStud1 = new PhdStudent("Vusal", "Mammadov", "male" , "aabbcc", "A", "Engineering");
        Teacher t = new Teacher(null, null, null, null, null);
        System.out.println(t.firstName);
        System.out.println(pStud.equals(pStud1));
    }
}

class Person {
    public String firstName;
    private String lastName;
    private String gender;

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " " + gender;
    }

    public boolean equals(Person p) {
        return this.firstName.equals(p.firstName) && this.lastName.equals(p.lastName) && this.gender.equals(p.gender);
    }

}

class Teacher extends Person {
    private String department;
    private String courses;

    public Teacher(String firstName, String lastName, String gender, String department, String courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() {
        return department;
    }

    public String getCourses() {
        return courses;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return this.getFirstName() + " " + this.getLastName() + " " + this.getGender() + " " + department + " "
                + courses;
    }

    public boolean equals(Teacher t) {
        return this.getFirstName().equals(t.getFirstName()) && this.getLastName().equals(t.getLastName())
                && this.getGender().equals(t.getGender()) && this.department.equals(t.department)
                && this.courses.equals(t.courses);
    }
}

class Student extends Person {
    private String studentID;

    public Student(String firstName, String lastName, String gender, String studentID) {
        super(firstName, lastName, gender);
        this.studentID = studentID;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    @Override
    public String toString() {
        return this.getFirstName() + " " + this.getLastName() + " " + this.getGender() + " " + studentID;
    }

    public boolean equals(Student s) {
        return this.getFirstName().equals(s.getFirstName()) && this.getLastName().equals(s.getLastName())
                && this.getGender().equals(s.getGender()) && this.studentID.equals(s.getStudentID());
    }
}

class PhdStudent extends Student {
    private String department;
    private String courses;

    public PhdStudent(String firstName, String lastName, String gender, String studentID, String department,
            String courses) {
        super(firstName, lastName, gender, studentID);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() {
        return department;
    }

    public String getCourses() {
        return courses;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return this.getFirstName() + " " + this.getLastName() + " " + this.getGender() + " "  + this.getStudentID() + " " + department + " "
                + courses;
    }

    public boolean equals(PhdStudent pStud) {
        return this.getFirstName().equals(pStud.getFirstName()) && this.getLastName().equals(pStud.getLastName())
                && this.getGender().equals(pStud.getGender()) && this.getStudentID().equals(pStud.getStudentID()) && this.department.equals(pStud.department)
                && this.courses.equals(pStud.courses);
    }
}