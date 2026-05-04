import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

interface Mappable {
    void render();

    static double[] stringToLatLon(String location) {
        String[] split = location.split(",");
        double lat = Double.parseDouble(split[0]);
        double lng = Double.parseDouble(split[1]);
        return new double[]{lat, lng};
    }
}

abstract class Point implements Mappable {
    private double[] location;

    public Point(String location) {
        this.location = Mappable.stringToLatLon(location);
    }

    @Override
    public void render() {
        System.out.println("Render " + this + " as POINT (" + location() + ")");
    }

    public String location() {
        return Arrays.toString(location);
    }
}

abstract class Line implements Mappable {
    private double[][] locations;

    public Line(String... locations) {
        this.locations = new double[locations.length][];
        for (int i = 0; i < locations.length; i++) {
            this.locations[i] = Mappable.stringToLatLon(locations[i]);
        }
    }

    @Override
    public void render() {
        System.out.println("Render " + this + " as LINE (" + locations() + ")");
    }

    public String locations() {
        return Arrays.deepToString(locations);
    }
}

class Park extends Point {
    private String name;

    public Park(String name, String location) {
        super(location);
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " National Park";
    }
}

class River extends Line {
    private String name;

    public River(String name, String... locations) {
        super(locations);
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " River";
    }
}

class Layer<T extends Mappable> {
    private List<T> layerElements = new ArrayList<>();

    public Layer(T[] elements) {
        this.layerElements.addAll(List.of(elements));
    }

    public void addElements(T... elements) {
        this.layerElements.addAll(List.of(elements));
    }

    public void renderLayer() {
        for (T element : layerElements) {
            element.render();
        }
    }
}

public class challenge_18 {
    public static void main(String[] args) {
        Park[] nationalParks = new Park[]{
                new Park("Pirita jõeoru MKA", "59.470554, 24.865137"),
                new Park("Mäealuse MKA", "59.519737, 24.872467"),
                new Park("Krillimäe MKA", "59.538170, 24.820246"),
                new Park("Leidissoo LKA", "59.129381, 23.713533"),
        };

        Layer<Park> parkLayer = new Layer<>(nationalParks);
        parkLayer.renderLayer();

        River[] rivers = new River[]{
                new River("Pirita jõgi", "59.465427, 24.832956", "59.466783, 24.873256", "59.458080, 24.899915"),
                new River("Keila jõgi", "59.403227, 24.280680", "59.384197, 24.314466", "59.367600, 24.350924")
        };

        Layer<River> riverLayer = new Layer<>(rivers);
        riverLayer.addElements(new River("Pärnu jõgi", "58.387391, 24.484892", "58.499331, 24.866929", "58.581174, 25.007622"));
        riverLayer.renderLayer();
    }
}