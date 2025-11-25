//  Joseph Belmonte

package BicycleProgram;

public class Bicycle {
    static class Wheel {
        private double diameter, width;
        public Wheel() { diameter = 16; width = 1; }
        public Wheel(double d, double w) {
            setDiameter(d); setWidth(w);
        }
        public void setDiameter(double d) { diameter = (d >= 16 && d <= 55) ? d : 16; }
        public void setWidth(double w) { width = (w >= 1 && w <= 2.5) ? w : 1; }
        public double getDiameter() { return diameter; }
        public double getWidth() { return width; }
        public boolean equals(Wheel o) { return diameter == o.diameter && width == o.width; }
        public String toString() { return "[Wheel] Diameter: " + diameter + " Width: " + width; }
    }

    static class Frame {
        private double size; private String type;
        public Frame() { size = 18.5; type = "diamond"; }
        public Frame(double s, String t) { setSize(s); setType(t); }
        public void setSize(double s) { size = (s >= 18.5 && s <= 60) ? s : 18.5; }
        public void setType(String t) {
            if (t.equals("Diamond") || t.equals("Step-Through") || t.equals("Truss") || t.equals("Penny-Farthing"))
                type = t;
            else type = "diamond";
        }
        public double getSize() { return size; }
        public String getType() { return type; }
        public boolean equals(Frame o) { return size == o.size && type.equals(o.type); }
        public String toString() { return "[Frame] Size: " + size + " Type: " + type; }
    }

    private String make;
    private Wheel frontWheel, backWheel;
    private Frame frame;

    public Bicycle() {
        make = "none"; frontWheel = new Wheel(); backWheel = new Wheel(); frame = new Frame();
    }

    public Bicycle(String m, Wheel f, Wheel b, Frame fr) {
        setMake(m); setFrontWheel(f); setBackWheel(b); setFrame(fr);
    }

    public void setMake(String m) { make = (m != null && !m.isEmpty()) ? m : "none"; }
    public void setFrontWheel(Wheel f) { frontWheel = (f != null) ? f : new Wheel(); }
    public void setBackWheel(Wheel b) { backWheel = (b != null) ? b : new Wheel(); }
    public void setFrame(Frame fr) { frame = (fr != null) ? fr : new Frame(); }
    public boolean equals(Bicycle o) {
        return make.equalsIgnoreCase(o.make) && frontWheel.equals(o.frontWheel)
                && backWheel.equals(o.backWheel) && frame.equals(o.frame);
    }
    public String toString() {
        return "[Bicycle] Make: " + make + " Front Wheel: " + frontWheel +
                " Back Wheel: " + backWheel + " Frame: " + frame;
    }

    public static void main(String[] args) {
        System.out.println("---------------------------------");
        System.out.println("Welcome to the Bicycle Builder Tester!");
        System.out.println("---------------------------------");
        System.out.println("\nFirst we will create a \"Default\" Bicycle");
        Bicycle b1 = new Bicycle();
        System.out.println("\nPrinting the Bicycle's data");
        System.out.println("Bicycle's make: " + b1.make);
        System.out.println("Bicycle's front wheel: Diameter " + b1.frontWheel.getDiameter() + " Width: " + b1.frontWheel.getWidth());
        System.out.println("Bicycle's back wheel: Diameter " + b1.backWheel.getDiameter() + " Width: " + b1.backWheel.getWidth());
        System.out.println("Bicycle's frame: Size: " + b1.frame.getSize() + " Type: " + b1.frame.getType());

        System.out.println("\nTesting the toString method");
        System.out.println(b1);

        System.out.println("\nSetting invalid values for the default bike's wheels and frame");
        b1.frontWheel.setDiameter(10);
        b1.frontWheel.setWidth(3);
        b1.frame.setSize(100);
        b1.frame.setType("banana");
        System.out.println(b1);

        System.out.println("\nCreating another bike using the parameterized constructor");
        Bicycle b2 = new Bicycle("Big Wheel", new Wheel(55,2.5), new Wheel(18,2), new Frame(60,"Penny-Farthing"));
        System.out.println(b2);

        System.out.println("\nCreating another bike using the parameterized constructor with invalid values");
        Bicycle b3 = new Bicycle("", new Wheel(10,5), new Wheel(5,9), new Frame(100,"plastic"));
        System.out.println(b3);

        System.out.println("\nChecking the \"equals\" method");
        System.out.println("Does the first and third bicycles have different memory addresses? " + (b1 != b3));
        System.out.println("Does the first and third bicycles have the same properties? " + b1.equals(b3));

        System.out.println("\n---------------------------------");
        System.out.println("Tests Complete! Goodbye");
        System.out.println("---------------------------------");
    }
}