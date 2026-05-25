package example.btvn4;

public class Television extends Device implements Connectable {

    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    void turnOn() {
        System.out.println(name + " is turning ON.");
    }

    @Override
    void turnOff() {
        System.out.println(name + " is turning OFF.");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " connected to Wifi.");
    }
}
