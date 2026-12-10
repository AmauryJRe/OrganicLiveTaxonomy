package OLT.Branch;

import OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Felidae.Felinae.CommonSickness;

import java.util.List;

public class Taxonomy {


    private String Phylum="";
    private String Subclass="";
    private String Order="";
    private String Suborder="";
    private String Family="";
    private String SubFamily="";
    private String Genus="";
    private String Species="";

    public Taxonomy(String[] args) {
        Phylum = args[0];
        Subclass = args[1];
        Order = args[2];
        Suborder = args[3];
        Family = args[4];
        SubFamily = args[5];
        Genus = args[6];
        Species = args[7];
    }

    public String getFamily(){return "";}

    public List<String> knownDeceasses(String family) {
        return CommonSickness.CommonSickness(family);
    }

    public List<String> treatment(String family) {
        return CommonSickness.CommonTreatment(family);
    }

    public String taxonomyData() {

        String data = "Phylum: " + Phylum + "\n" +
                "SubClass: " + Subclass + "\n" +
                "Order: " + Order + "\n" +
                "Suborder: " + Suborder + "\n" +
                "Family: " + Family + "\n" +
                "Subfamily: " + SubFamily + "\n" +
                "Genus: " + Genus + "\n" +
                "Species: " + Species;
        return data;
    }

    public String getGenus() {
        return Genus;
    }

    public String getSpecies() {
        return Species;
    }
}
