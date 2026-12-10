//package OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Felidae.Felinae;
//
//import OLT.Branch.Taxonomy;
//
//public class Prionailurus extends Taxonomy implements Felinae {
//    private String Genus = Subattributes.Genus.Prionailurus.name();
//    private String Species = "";
//
//    /**
//     * Options:
//     *
//     * @param option to choose between species <br>
//     *               1:Prionailurus_bengalensis<br>
//     *               2:Prionailurus_javanensis<br>
//     *               3:Prionailurus_planiceps<br>
//     *               4:Prionailurus_rubiginosus<br>
//     *               5:Prionailurus_viverrinus
//     */
//    public Prionailurus(int option) {
//        switch (option) {
//            case 1:
//                Species = Subattributes.Species.Prionailurus_bengalensis.name();
//                break;
//            case 2:
//                Species = Subattributes.Species.Prionailurus_javanensis.name();
//                break;
//            case 3:
//                Species = Subattributes.Species.Prionailurus_planiceps.name();
//                break;
//            case 4:
//                Species = Subattributes.Species.Prionailurus_rubiginosus.name();
//                break;
//            case 5:
//                Species = Subattributes.Species.Prionailurus_viverrinus.name();
//                break;
//        }
//    }
//
//    /**
//     * Default Species Prionailurus_viverrinus
//     */
//    public Prionailurus() {
//        Species = Subattributes.Species.Prionailurus_viverrinus.name();
//    }
//
//    public String taxonomyData() {
//
//        String data = "Phylum: " + Phylum + "\n" + "SubClass: " + Subclass + "\n" + "Order: " + Order + "\n" + "Suborder: " + Suborder + "\n" + "Family: " + Family + "\n" + "Subfamily: " + SubFamily + "\n" + "Genus: " + Genus + "\n" + "Species: " + Species;
//        return data;
//    }
//}
