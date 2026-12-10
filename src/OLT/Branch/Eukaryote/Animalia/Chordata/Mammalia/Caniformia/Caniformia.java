package OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Caniformia;

import OLT.Branch.Eukaryote.Animalia.Chordata.Chordata;
import OLT.Branch.Eukaryote.Animalia.Chordata.GeneralAttributes;

public interface Caniformia extends Chordata {
    String Order = GeneralAttributes.Order.Carnivora.name();
    String Suborder = GeneralAttributes.SubOrder.Caniformia.name();
    final String Family = GeneralAttributes.Family.Canidae.name();
}
