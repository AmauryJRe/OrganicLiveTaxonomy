package History;

public class Pet extends Animal {
    private final String type = "PET";
    private String name = "";

    public String getPetName() {
        return name;
    }

    public void setPetName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Pet Data: " + '\n' +
                "Name=" + name + '\n' +
                "Age=" + getAge().toString() + '\n' +
                "LastVist=" + getLastVist() + '\n';
    }
}
