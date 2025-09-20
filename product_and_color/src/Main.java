interface Product {
    Colour getColour();
}

class Colour {
    String colour;

    public Colour(String colour) {
        this.colour = colour;
    }
    public String getColour() {
        return colour;
    }
    public void setColour(String colour) {
        this.colour = colour;
    }
    @Override
    public String toString() {
        return colour;
    }
}
class Shelf implements Product {
    Colour colour;

    public Shelf(Colour colour) {
        this.colour = colour;
    }

    @Override
    public Colour getColour() {
        return colour;
    }
}

class Desk implements Product {
    Colour colour;

    public Desk(Colour colour) {
        this.colour = colour;
    }

    @Override
    public Colour getColour() {
        return colour;
    }
}
public class Main {
    public static void main(String[] args) {
        Colour red = new Colour("Red");
        Colour blue = new Colour("Blue");

        Shelf shelf = new Shelf(red);
        Desk desk = new Desk(blue);

        System.out.println("Shelf colour: " + shelf.getColour());
        System.out.println("Desk colour: " + desk.getColour());
    }
}
