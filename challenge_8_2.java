import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Stone {
    protected int x;
    protected int y;

    public Stone(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

class Weed extends Stone {
    protected boolean alive = true;
    protected int age = 0;
    protected int maxAge;

    public Weed(int x, int y, int maxAge) {
        super(x, y);
        this.maxAge = maxAge;
    }

    public boolean isAlive() {
        return alive;
    }

    public void grow() {
        if (alive) {
            age++;
            if (age >= maxAge) {
                alive = false;
            }
        }
    }
}

class Fish extends Weed {
    public Fish(int x, int y, int maxAge) {
        super(x, y, maxAge);
    }

    public void move(int maxX, int maxY, List<Stone> pondObjects) {
        if (!alive) {
            return;
        }

        Random rand = new Random();
        int nextX = x + rand.nextInt(3) - 1;
        int nextY = y + rand.nextInt(3) - 1;

        if (nextX >= 0 && nextX < maxX && nextY >= 0 && nextY < maxY) {
            boolean occupied = false;
            for (Stone obj : pondObjects) {
                if (obj != this && obj.getX() == nextX && obj.getY() == nextY) {
                    occupied = true;
                    break;
                }
            }
            if (!occupied) {
                x = nextX;
                y = nextY;
            }
        }
    }
}

public class challenge_8_2 {
    public static void main(String[] args) {
        List<Stone> pondObjects = new ArrayList<>();
        pondObjects.add(new Stone(1, 1));
        pondObjects.add(new Weed(2, 2, 5));
        pondObjects.add(new Fish(5, 5, 8));

        for (int i = 1; i <= 10; i++) {
            System.out.println("Cycle: " + i);
            for (Stone obj : pondObjects) {
                if (obj instanceof Fish fish) {
                    fish.move(10, 10, pondObjects);
                    fish.grow();
                    System.out.println("Fish at (" + fish.getX() + "," + fish.getY() + ") Alive: " + fish.isAlive());
                } else if (obj instanceof Weed weed) {
                    weed.grow();
                    System.out.println("Weed at (" + weed.getX() + "," + weed.getY() + ") Alive: " + weed.isAlive());
                } else if (obj instanceof Stone stone) {
                    System.out.println("Stone at (" + stone.getX() + "," + stone.getY() + ")");
                }
            }
            System.out.println();
        }
    }
}