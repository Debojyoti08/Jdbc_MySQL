public class Student {
    private int id;
    private String name;
    private int phno;
    private String City;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPhno() {
        return phno;
    }

    public void setPhno(int phno) {
        this.phno = phno;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public Student(int id, String name, int phno, String city) {
        super();
        this.id = id;
        this.name = name;
        this.phno = phno;
        this.City = city;
    }

    public Student(String name, int phno, String city) {
        this.name = name;
        this.phno = phno;
        this.City = city;
    }

    public Student() {
        super();
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phno=" + phno +
                ", City='" + City + '\'' +
                '}';
    }
}