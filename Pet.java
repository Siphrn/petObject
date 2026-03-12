public class Pet {
    public String name;
    public String type;
    public int age;

    public Pet(String nameInput, String breed, int petAge){
        name = nameInput;
        type = breed;
        age = petAge;
    }

    public String getInfo(){
        return "Name: " + name + "\nType: " + type + "\nAge: " + age;
    }

    public static void main(String[] args) {
        Pet Toby = new Pet("Toby", "Dog", 5);
        System.out.println(Toby.getInfo());
    }
}
