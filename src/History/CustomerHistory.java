package History;

import java.util.ArrayList;
import java.util.List;

public class CustomerHistory {
    private String customerName = "";
    private int customerAge = 0;
    private String customerAddress = "";
    private List<Animal> customerAnimals = new ArrayList<>();

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getCustomerAge() {
        return customerAge;
    }

    public void setCustomerAge(int customerAge) {
        this.customerAge = customerAge;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public List<Animal> getCustomerAnimals() {
        return customerAnimals;
    }

    public void setCustomerAnimals(List<Animal> customerAnimals) {
        this.customerAnimals = customerAnimals;
    }

    public void updateCustomerAnimal(Animal animal, int position){
        customerAnimals.set(position,animal);
    }

    public void addAnimal(Animal animal){
        customerAnimals.add(animal);
    }

    @Override
    public String toString() {
        return "CustomerHistory{" +
                "customerName='" + customerName + '\'' +
                ", customerAge=" + customerAge +
                ", customerAddress='" + customerAddress + '\'' +
                '}';
    }
}
