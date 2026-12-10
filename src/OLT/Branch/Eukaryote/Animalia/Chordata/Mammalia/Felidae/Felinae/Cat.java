package OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Felidae.Felinae;

import OLT.Branch.Taxonomy;

public class Cat extends Taxonomy implements Felinae {
    private String Species = "";

    /**
     * Options:
     *
     * @param option to choose between species <br>
     *               1:Felis_bieti<br>
     *               2:Felis_catus<br>
     *               3:Felis_chaus<br>
     *               4:Felis_lybica<br>
     *               5:Felis_margarita<br>
     *               6:Felis_nigripes<br>
     *               7:Felis_silvestris
     */
    public Cat(int option) {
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
        String Genus = Subattributes.Genus.Felis.name();
        parameters[6] = Genus;
        String Species = switch (option) {
            case 1 -> Subattributes.Species.Felis_bieti.name();
            case 2 -> Subattributes.Species.Felis_catus.name();
            case 3 -> Subattributes.Species.Felis_chaus.name();
            case 4 -> Subattributes.Species.Felis_lybica.name();
            case 5 -> Subattributes.Species.Felis_margarita.name();
            case 6 -> Subattributes.Species.Felis_nigripes.name();
            default -> Subattributes.Species.Felis_silvestris.name();
        };
        parameters[7] = Species;
        return parameters;
    }
}
