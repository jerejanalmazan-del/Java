class Fan {
    // instance variables
    public int speed;
    public String color;
    private boolean power;

    // static values for sppeed
    public static final int SLOW = 1;
    public static final int MEDIUM = 2;
    public static final int FAST = 3;

    // constructor
    public Fan() {
        speed = SLOW;
        color = "black";
        power = false;
    }

    public Fan(int speed, String color, boolean power) {
        this.speed = speed;
        this.color = color;
        this.power = power;
    }
    
    // method to return fan info
    public String displayAll() {
        if (power) {
            return "Fan is ON\nSpeed: " + speed + " SLOW" + "\nColor: " + color;
        } else {
            return "Fan is OFF\nColor: " + color;
        }
    }
      public static void main(String[] args) {
        Fann.main(args);
    }
}

public class Fann {

    public static void main(String[] args) {

        Fan fan1 = new Fan();  // OFF

        Fan fan2 = new Fan(Fan.SLOW, "black", true);  // ON

        System.out.println("Fan 1:");
        System.out.println(fan1.displayAll());

        System.out.println("\nFan 2:");
        System.out.println(fan2.displayAll());
    }
}
