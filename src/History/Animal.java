package History;

import OLT.Branch.Taxonomy;
import kotlin.jvm.JvmClassMappingKt;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Animal {
    private AnimalAge age;
    private Date lastVist =null;
    private List<Visit> visits = new ArrayList<>();
    private Taxonomy taxonomy = null;

    public String getAgeString() {
        return age.toString();
    }
    public AnimalAge getAge(){
        return age;
    }

    public void setAge(int days,int weeks,int months,int years) {
        this.age = new AnimalAge(days, weeks, months, years);
    }

    public Date getLastVist() {
        return lastVist;
    }

    public void setLastVist(Date lastVist) {
        this.lastVist = lastVist;
    }

    public List<Visit> getVisits() {
        return visits;
    }

    public void setVisits(List<Visit> visits) {
        this.visits = visits;
    }

    public void addVisit(Visit visit){
        visits.add(visit);
    }

    public void updateVisit(int position, Visit visit){
        visits.set(position,visit);
    }

    public Taxonomy getTaxonomy() {
        return taxonomy;
    }

    public void setTaxonomy(Taxonomy taxonomy) {
        this.taxonomy = taxonomy;
    }
}
