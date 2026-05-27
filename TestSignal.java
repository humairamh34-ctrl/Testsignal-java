// ==========================================
// 1. SUPERCLASS: Computer
// ==========================================
class Computer {
    public String ipAddress;
    public int cpuClock;
    public int memory;
    public int storage;

    public void getInfo() {
        System.out.println("Computer Info");
    }
}

// ==========================================
// 2. INTERFACES
// ==========================================
interface WiFi {
    void sendData();
}

interface Radio {
    void sendSignal();
}

// ==========================================
// 3. SUBCLASSES & IMPLEMENTATIONS
// ==========================================
class Desktop extends Computer implements WiFi {
    public int battCapacity;

    @Override
    public void sendData() {
        System.out.println("Controlling data desktop via wifi...");
    }
}

class RaspberryPi extends Computer implements WiFi, Radio {
    public int numSocket;

    @Override
    public void sendData() {
        System.out.println("Controlling data raspberrypi via wifi...");
    }

    @Override
    public void sendSignal() {
        System.out.println("Controlling data raspberrypi via radio...");
    }
}

class Drone implements WiFi, Radio {
    public int maxSpeed;
    public int maxAltitude;

    @Override
    public void sendData() {
        System.out.println("Controlling data drone via wifi...");
    }

    @Override
    public void sendSignal() {
        System.out.println("Controlling data drone via radio...");
    }
}

// ==========================================
// 4. CLASS OPERATOR (Sesuai Diagram)
// ==========================================
class Operator {
    public void wifiControl(WiFi wifi) {
        wifi.sendData();
    }

    public void radioControl(Radio radio) {
        radio.sendSignal();
    }
}

// ==========================================
// 5. MAIN CLASS (Nama File: TestSignal.java)
// ==========================================
public class TestSignal {
    public static void main(String[] args) {
        // Membuat objek peranti
        Desktop desk = new Desktop();
        RaspberryPi pi = new RaspberryPi();
        Drone drone = new Drone();
        
        // Membuat objek Operator
        Operator op = new Operator();

        // Eksekusi kontrol via Operator sesuai urutan output
        op.wifiControl(desk);
        op.wifiControl(pi);
        op.wifiControl(drone);
        op.radioControl(pi);
        op.radioControl(drone);
    }
}
