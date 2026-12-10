package History;

public class AnimalAge {
    private int days;
    private int weeks;
    private int months;
    private int years;

    public AnimalAge(int days, int weeks, int months, int years) {
        this.days = days;
        this.weeks = weeks;
        this.months = months;
        this.years = years;
    }

    public int getYears() {
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }

    public int getMonths() {
        return months;
    }

    public void setMonths(int months) {
        this.months = months;
    }

    public int getWeeks() {
        return weeks;
    }

    public void setWeeks(int weeks) {
        this.weeks = weeks;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    @Override
    public String toString() {

        return "years=" + years +
                ", months=" + months +
                ", weeks=" + weeks +
                " days=" + days;
    }
}
