package OLT.Branch.Eukaryote.Animalia.Chordata.Mammalia.Caniformia.Mephitidae;

import java.util.Arrays;
import java.util.List;

public class CommonSickness {
    private static List<String> felidaeSickness = Arrays.asList(new String[]{"tick-borne parasites", " systemic amyloidosis", "viral feline illnesses", "obesity", "dental disease"});
    private static List<String> felidaeTreatment = Arrays.asList(new String[]{"vaccine for feline panleukopenia (FPV)", "vaccine for feline calicivirus (FCV)", "vaccine for feline herpesvirus (FHV)",
            "heartworm preventives", "flea preventives", "tick preventives"});

    public static List<String> CommonSickness(String family){
        return felidaeSickness;
    }

    public static List<String> CommonTreatment(String family) {
        return felidaeTreatment;
    }
}
