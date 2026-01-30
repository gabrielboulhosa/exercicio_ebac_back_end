public class App {
    public static void main(String[] args) {
        Garagem<Honda> garagemHonda = new Garagem<Honda>(new Honda("civic", "Honda"));
        Garagem<Toyota> garagemToyota = new Garagem<Toyota>(new Toyota("corolla", "Toyota"));

        garagemHonda.acelerar();
        garagemToyota.acelerar();

    }
}
