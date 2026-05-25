package example.btvn4;

public class Main {
    public static void main(String[] args) {

        Device[] devices = {
                new SmartPhone(1, "iPhone 15"),
                new Laptop(2, "Dell XPS"),
                new Television(3, "Samsung TV")
        };
        for (Device d : devices) {
            System.out.println("");
            d.showInfo();
            d.turnOn();

            if (d instanceof Connectable) {
                Connectable c = (Connectable) d;
                c.connectWifi();
            }
            if (d instanceof Chargeable) {
                Chargeable ch = (Chargeable) d;
                ch.charge();
            }
            d.turnOff();
        }
    }
}
