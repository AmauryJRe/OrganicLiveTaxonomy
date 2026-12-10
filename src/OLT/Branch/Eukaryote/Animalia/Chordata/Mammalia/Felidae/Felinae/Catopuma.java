//package OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Felidae.Felinae;
//
//import OLT.Branch.Taxonomy;
//
//public class Catopuma extends Taxonomy implements Felinae {
//    private String Genus = Subattributes.Genus.Catopuma.name();
//    private String Species = "";
//
//    /**
//     * Options:
//     *
//     * @param option to choose between species <br>
//     *               1: Catopuma_badia <br>
//     *               2: Catopuma_temminckii
//     *
//     */
//    public Catopuma(int option) {
//        switch (option) {
//            case 1:
//                Species = Subattributes.Species.Catopuma_badia.name();
//                break;
//            case 2:
//                Species = Subattributes.Species.Catopuma_temminckii.name();
//        }
//    }
//
//    /**
//     * Default Species Catopuma_temminckii
//     */
//    public Catopuma() {
//        Species = Subattributes.Species.Catopuma_temminckii.name();
//    }
//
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
//}
