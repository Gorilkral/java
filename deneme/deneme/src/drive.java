import pack1.deneme;

public class drive {
    public static void main(String[] args) {
        deneme overload = new deneme();
        deneme ulke = new deneme("turkie",5000);
        System.out.println("dunya nufusu: "+ ulke.getTotalPopulation());
        System.out.println("ulke ismi: "+ ulke.getCountryName());
        System.out.println("ulke nufusu: "+ ulke.getPopulation());
        ulke.DeathInCountry();
        System.out.println("ulke nufusun artik: "+ ulke.getPopulation());
        ulke.DeathNotInCountry();
        System.out.println("dunyanufusu: "+ ulke.getTotalPopulation());
    }
}
