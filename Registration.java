class ContactInfo implements Cloneable {
    String email;
    String phone;

    public ContactInfo(String email, String phone) {
        this.email = email;
        this.phone = phone;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Email: " + email + ", Phone: " + phone;
    }
}

class Student implements Cloneable {
    String id;
    String name;
    ContactInfo contact;

    public Student(String id, String name, ContactInfo contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // shallow copy
    }

    @Override
    public String toString() {
        return "Student ID: " + id + ", Name: " + name + ", " + contact;
    }
}

public class Registration {
    public static void main(String[] args) throws CloneNotSupportedException {
        ContactInfo c1 = new ContactInfo("ritika@mail.com", "9876543210");
        Student s1 = new Student("S101", "Ritika", c1);

        Student shallowCopy = (Student) s1.clone();

        System.out.println("Before change:");
        System.out.println("Original: " + s1);
        System.out.println("Shallow Copy: " + shallowCopy);

        s1.contact.email = "updated@mail.com";

        System.out.println("\nAfter modifying original contact:");
        System.out.println("Original: " + s1);
        System.out.println("Shallow Copy: " + shallowCopy);
    }
}
