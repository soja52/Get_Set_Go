class Person {
    private String name;  // private variable
    private int age;

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age
    public void setAge(int age) {
        if (age > 0) {   // validation
            this.age = age;
        } else {
            System.out.println("Invalid age");
        }
    }
}

public class age_get_set {
    public static void main(String[] args) {
        Person p = new Person();

        p.setName("John");   // setting value
        p.setAge(25);

        System.out.println(p.getName()); // getting value
        System.out.println(p.getAge());
    }
}
