package Task1;

public class Person {
    private String lastName;
    private String firstName;
    private Address homeAddress;

    public Person(String firstName, String lastName, Address homeAddress) { // Constructor to add a Person
        this.firstName = firstName;
        this.lastName = lastName;
        this.homeAddress = homeAddress;
    }
    
    public String toString() {
        return firstName + " " + lastName + ", " + homeAddress;
    }
}
