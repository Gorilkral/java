package pack1;

public class deneme {

    String CountryName;
    double Population;
    static double TotalPopulation = 800000000d;

    public deneme() {
        System.out.println("overload yapacam");
    }
    public deneme(String CountryName, double Population) {
    this.CountryName = CountryName;
    this.Population = Population;

    }

    public void setCountryName(String CountryName) {
        this.CountryName = CountryName;
    }

    public void setPopulation(double Population) {
        this.Population = Population;
    }

    public static void setTotalPopulation(double TotalPopulation) {
        deneme.TotalPopulation = TotalPopulation;
    }

    public String getCountryName() {
        return CountryName;
    }

    public double getPopulation() {
        return Population;
    }

    public static double getTotalPopulation() {
        return TotalPopulation;
    }
    public void DeathInCountry(){
        System.out.println("ulkende biri oldu kardes");
        TotalPopulation--;
        Population--;
    }
    public void DeathNotInCountry(){
        System.out.println("dunyada biri oldu bosver");
        TotalPopulation--;
    }
}

