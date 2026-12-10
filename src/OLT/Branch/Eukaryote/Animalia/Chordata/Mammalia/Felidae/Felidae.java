package OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Felidae;

import OLT.Branch.Eukaryote.Animalia.Chordata.Chordata;
import OLT.Branch.Eukaryote.Animalia.Chordata.GeneralAttributes;

public interface Felidae extends Chordata {
   String Order = GeneralAttributes.Order.Carnivora.name();
   String Suborder = GeneralAttributes.SubOrder.Feliformia.name();
   final String Family = GeneralAttributes.Family.Felidae.name();
}
