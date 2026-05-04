import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Stone {
    protected int x;
    protected int y;
    protected boolean processed = false;

    public Stone(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void reset() {
        processed = false;
    }

    public void setProcessed(boolean processed) {
        this.processed = processed;
    }

    public boolean isProcessed() {
        return processed;
    }

    @Override
    public String toString() {
        return "S";
    }
}

class Weed extends Stone {
    protected int age = 0;
    protected int maxAge;

    public Weed(int x, int y, int maxAge) {
        super(x, y);
        this.maxAge = maxAge;
    }

    public boolean grow() {
        age++;
        return age < maxAge;
    }

    public void spread(Stone[][] pond, Random rand) {
        if (rand.nextDouble() > 0.15) return;
        List<int[]> neighbors = getEmptyNeighbors(pond);
        if (!neighbors.isEmpty()) {
            int[] target = neighbors.get(rand.nextInt(neighbors.size()));
            Weed newWeed = new Weed(target[0], target[1], 15 + rand.nextInt(10));
            newWeed.setProcessed(true);
            pond[target[1]][target[0]] = newWeed;
        }
    }

    protected List<int[]> getEmptyNeighbors(Stone[][] pond) {
        List<int[]> empty = new ArrayList<>();
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue;
                int nx = x + i;
                int ny = y + j;
                if (nx >= 0 && nx < pond[0].length && ny >= 0 && ny < pond.length) {
                    if (pond[ny][nx] == null) {
                        empty.add(new int[]{nx, ny});
                    }
                }
            }
        }
        return empty;
    }

    @Override
    public String toString() {
        return "W";
    }
}

class Fish extends Weed {
    private int hunger = 0;
    private int maxHunger;

    public Fish(int x, int y, int maxAge, int maxHunger) {
        super(x, y, maxAge);
        this.maxHunger = maxHunger;
    }

    @Override
    public boolean grow() {
        hunger++;
        if (hunger >= maxHunger) return false;
        return super.grow();
    }

    public void moveOrEat(Stone[][] pond, Random rand) {
        List<int[]> prey = new ArrayList<>();
        List<int[]> empty = new ArrayList<>();

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue;
                int nx = x + i;
                int ny = y + j;
                if (nx >= 0 && nx < pond[0].length && ny >= 0 && ny < pond.length) {
                    if (pond[ny][nx] instanceof Weed && !(pond[ny][nx] instanceof Fish)) {
                        prey.add(new int[]{nx, ny});
                    } else if (pond[ny][nx] == null) {
                        empty.add(new int[]{nx, ny});
                    }
                }
            }
        }

        int oldX = x;
        int oldY = y;

        if (!prey.isEmpty()) {
            int[] target = prey.get(rand.nextInt(prey.size()));
            hunger = 0;
            updatePosition(pond, oldX, oldY, target[0], target[1]);
        } else if (!empty.isEmpty()) {
            int[] target = empty.get(rand.nextInt(empty.size()));
            updatePosition(pond, oldX, oldY, target[0], target[1]);
        }
    }

    private void updatePosition(Stone[][] pond, int ox, int oy, int nx, int ny) {
        pond[oy][ox] = null;
        this.x = nx;
        this.y = ny;
        this.setProcessed(true);
        pond[ny][nx] = this;
    }

    @Override
    public String toString() {
        return "F";
    }
}

public class challenge_13 {
    public static void main(String[] args) {
        int size = 10;
        Stone[][] pond = new Stone[size][size];
        Random rand = new Random();

        pond[2][2] = new Stone(2, 2);
        pond[7][7] = new Stone(7, 7);
        for (int i = 0; i < 8; i++) {
            int rx = rand.nextInt(size), ry = rand.nextInt(size);
            if (pond[ry][rx] == null) pond[ry][rx] = new Weed(rx, ry, 10 + rand.nextInt(5));
        }
        pond[5][5] = new Fish(5, 5, 20, 5);

        for (int cycle = 1; cycle <= 20; cycle++) {
            System.out.println("Cycle: " + cycle);
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    System.out.print(pond[y][x] == null ? "[ ]" : "[" + pond[y][x] + "]");
                }
                System.out.println();
            }

            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    Stone obj = pond[y][x];
                    if (obj != null && !obj.isProcessed()) {
                        obj.setProcessed(true);
                        if (obj instanceof Fish fish) {
                            if (!fish.grow()) {
                                pond[y][x] = null;
                            } else {
                                fish.moveOrEat(pond, rand);
                            }
                        } else if (obj instanceof Weed weed) {
                            if (!weed.grow()) {
                                pond[y][x] = null;
                            } else {
                                weed.spread(pond, rand);
                            }
                        }
                    }
                }
            }

            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (pond[y][x] != null) pond[y][x].reset();
                }
            }
            System.out.println();
        }
    }
}