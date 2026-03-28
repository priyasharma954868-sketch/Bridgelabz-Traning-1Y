package Com.Gla.ScenarioBased;

public class Contact {
    protected String name;
    protected String phoneNumber;

    public Contact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phoneNumber);
    }
}

