package OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Felidae.Felinae;

import OLT.Branch.Taxonomy;

public class Caracal extends Taxonomy implements Felinae {
    /**
     * Options:
     *
     * @param option to choose between species <br>
     *               1: Caracal_aurata <br>
     *               2: Caracal_caracal
     */
    public Caracal(int option) {
        super(arguments(option));
    }

    private static String[] arguments(int option) {
        String[] parameters = new String[8];
        parameters[0] = Phylum;
        parameters[1] = Subclass;
        parameters[2] = Order;
        parameters[3] = Suborder;
        parameters[4] = Family;
        parameters[5] = SubFamily;
        String Genus = Subattributes.Genus.Caracal.name();
        parameters[6] = Genus;
        String Species = option == 1 ? Subattributes.Species.Caracal_aurata.name() : Subattributes.Species.Caracal_caracal.name();
        parameters[7] = Species;
        return parameters;
    }

//    public String taxonomyData() {
//
//        String data = "Phylum: " + Phylum + "\n" +
//                "SubClass: " + Subclass + "\n" +
//                "Order: " + Order + "\n" +
//                "Suborder: " + Suborder + "\n" +
//                "Family: " + Family + "\n" +
//                "Subfamily: " + SubFamily + "\n" +
//                "Genus: " + Genus + "\n" +
//                "Species: " + Species;
//        return data;
//    }
//
//    public String getGenus() {
//        return Genus;
//    }
//
//    public String getSpecies() {
//        return Species;
//    }
}

