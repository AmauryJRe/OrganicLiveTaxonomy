package History;

import java.util.Date;

public class Visit {
    private String reazonForVisit = "";
    private String Status = IllnessStatus.NOT_SICK.name();
    private boolean needtreatment = false;
    private String treatment = "";
    private Date visitDate = null;

    public String getReazonForVisit() {
        return reazonForVisit;
    }

    public void setReazonForVisit(String reazonForVisit) {
        this.reazonForVisit = reazonForVisit;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public boolean isNeedtreatment() {
        return needtreatment;
    }

    public void setNeedtreatment(boolean needtreatment) {
        this.needtreatment = needtreatment;
    }

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public Date getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(Date visitDate) {
        this.visitDate = visitDate;
    }

    @Override
    public String toString() {
        return "Visit{" +
                "reazonForVisit='" + reazonForVisit + '\'' +
                ", Status='" + Status + '\'' +
                ", needtreatment=" + needtreatment +
                ", treatment='" + treatment + '\'' +
                '}';
    }
}
