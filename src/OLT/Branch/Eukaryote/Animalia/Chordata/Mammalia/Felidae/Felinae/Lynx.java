//package OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Felidae.Felinae;
//
//import OLT.Branch.Taxonomy;
//
//public class Lynx extends Taxonomy implements Felinae {
//    private String Genus = Subattributes.Genus.Lynx.name();
//    private String Species = "";
//
//    /**
//     * Options:
//     *
//     * @param option to choose between species <br>
//     *               1:Lynx_canadensis<br>
//     *               2:Lynx_lynx<br>
//     *               3:Lynx_pardinus<br>
//     *               4:Lynx_rufus
//     */
//    public Lynx(int option) {
//        switch (option) {
//            case 1:
//                Species = Subattributes.Species.Lynx_canadensis.name();
//                break;
//            case 2:
//                Species = Subattributes.Species.Lynx_lynx.name();
//                break;
//            case 3:
//                Species = Subattributes.Species.Lynx_pardinus.name();
//                break;
//            case 4:
//                Species = Subattributes.Species.Lynx_rufus.name();
//                break;
//        }
//    }
//
//    /**
//     * Default Species Lynx_rufus
//     */
//    public Lynx() {
//        Species = Subattributes.Species.Lynx_rufus.name();
//    }
//
//    public String getFamily(){
//        return Family;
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
