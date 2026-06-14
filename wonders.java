class Wonder {
    void show() {
        System.out.println("Seven Wonders of the World");
    }
}

class TajMahal extends Wonder {
    void show() {
        System.out.println("Taj Mahal - Agra, India");
    }
}

class GreatWall extends Wonder {
    void show() {
        System.out.println("Great Wall of China - China");
    }
}

class Petra extends Wonder {
    void show() {
        System.out.println("Petra - Jordan");
    }
}

class Colosseum extends Wonder {
    void show() {
        System.out.println("Colosseum - Rome, Italy");
    }
}

class ChichenItza extends Wonder {
    void show() {
        System.out.println("Chichen Itza - Mexico");
    }
}

class MachuPicchu extends Wonder {
    void show() {
        System.out.println("Machu Picchu - Peru");
    }
}

class ChristRedeemer extends Wonder {
    void show() {
        System.out.println("Christ the Redeemer - Rio de Janeiro, Brazil");
    }
}

public class wonders{
    public static void main(String[] args) {
        Wonder w;

        w = new TajMahal();
        w.show();

        w = new GreatWall();
        w.show();

        w = new Petra();
        w.show();

        w = new Colosseum();
        w.show();

        w = new ChichenItza();
        w.show();

        w = new MachuPicchu();
        w.show();

        w = new ChristRedeemer();
        w.show();
    }
}
