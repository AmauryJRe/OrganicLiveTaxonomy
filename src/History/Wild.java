package History;

public class Wild extends Animal {
    private final String type = "WILD";
    private String name = "";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Wild Data: " + '\n' +
                "Name=" + name + '\n' +
                "Age=" + getAge().toString() + '\n' +
                "LastVist=" + getLastVist() + '\n';
    }
}
