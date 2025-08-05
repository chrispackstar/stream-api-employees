public class Employee {
    private String meno;
    private double plat;

    public Employee(String meno, double plat) {
        this.meno = meno;
        this.plat = plat;
    }

    public String getMeno() {
        return meno;
    }

    public double getPlat() {
        return plat;
    }

    @Override
    public String toString() {
        return meno + " - " + plat + "€";
    }
}
