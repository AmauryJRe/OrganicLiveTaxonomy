package Customer;

import History.*;

import java.util.Date;

public class Customer extends CustomerHistory {
    private String customerType = "";

    /**
     * Options:
     *
     * @param option to choose between species <br>
     *               1: PetOwner <br>
     *               2: Institution
     *
     */
    public Customer(int option) {
        switch (option) {
            case 1:
                customerType = CustomerType.PetOwner.name();
                break;
            case 2:
                customerType = CustomerType.Institution.name();
                break;
        }

    }

    /**
     * Default type Pet Owner
     */
    public Customer() {
        customerType = CustomerType.PetOwner.name();
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }


    public void addPet(Pet pet){
        addAnimal(pet);
    }

}
