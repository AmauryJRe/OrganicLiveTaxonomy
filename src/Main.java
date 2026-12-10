import Customer.Customer;
import History.Animal;
import History.IllnessStatus;
import History.Pet;
import History.Visit;
import OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Felidae.Felinae.Caracal;
import OLT.Branch.Taxonomy;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Date visitDate = new Date();

        Customer customer = new Customer();
        customer.setCustomerName("Amaury");
        customer.setCustomerAge(34);
        customer.setCustomerAddress("Somewere in the USA for now");

        Pet pet = new Pet();
        pet.setPetName("snowBall");
        pet.setAge(1,0,1,0);
        pet.setLastVist(visitDate);

        Visit visit = new Visit();
        visit.setVisitDate(visitDate);
        visit.setReazonForVisit("Routine Check");
        visit.setStatus(IllnessStatus.NOT_SICK.name());
        visit.setNeedtreatment(false);
        visit.setTreatment("N_A");

        Taxonomy petTaxonomy = new Caracal(2);
        pet.setTaxonomy(petTaxonomy );

        pet.addVisit(visit);
        customer.addPet(pet);

        System.out.println(customer.toString());
        customer.getCustomerAnimals().listIterator().forEachRemaining(animal -> System.out.println(animal.getTaxonomy().taxonomyData()));
        customer.getCustomerAnimals().listIterator().forEachRemaining(animal -> System.out.println(animal.toString()));
        List<Animal> pets = customer.getCustomerAnimals();
        List<String> knownDeceases = new ArrayList<>();
        for (int i = 0; i < pets.size(); i++) {
            knownDeceases =  pets.get(i).getTaxonomy().knownDeceasses(pet.getTaxonomy().getFamily());
            for (int j = 0; j < knownDeceases.size(); j++) {
                System.out.println(knownDeceases.get(j));
            }
        }
//        customer.getCustomerAnimals().listIterator().forEachRemaining(animal -> animal.getTaxonomy().knowDeceasses().listIterator().forEachRemaining(decease -> System.out.println()));
    }
}