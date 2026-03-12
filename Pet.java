// The Pet Class, declares name, type, and age variables.

public class Pet {
    public String name;
    public String type;
    public int age;

    // Constructor method, asking the user for a name, breed, and age.
    
    public Pet(String nameInput, String breed, int petAge){
        name = nameInput;
        type = breed;
        age = petAge;
    }

    // getInfo() method which displays the info from the constructor method on the terminal.
    public String getInfo(){
        return "Name: " + name + "\nType: " + type + "\nAge: " + age;
    }

    // An example of the method usage.
    public static void main(String[] args) {
        Pet Toby = new Pet("Toby", "Dog", 5);
        System.out.println(Toby.getInfo());
    }
}
