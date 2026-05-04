interface Mappable {
    String JSON_PROPERTY = """
            "properties" : { %s }""";

    String getLabel();

    String getGeometryType();

    String getIconType();

    default String toJSON() {
        return String.format("\"type\" : \"%s\", \"label\" : \"%s\", \"marker\" : \"%s\"",
                getGeometryType(), getLabel(), getIconType());
    }

    static void printProperties(Mappable instance) {
        System.out.println(String.format(JSON_PROPERTY, instance.toJSON()));
    }
}

class Building implements Mappable {
    private String name;
    private String usage;

    public Building(String name, String usage) {
        this.name = name;
        this.usage = usage;
    }

    @Override
    public String getLabel() {
        return name + " (" + usage + ")";
    }

    @Override
    public String getGeometryType() {
        return "POINT";
    }

    @Override
    public String getIconType() {
        return "ORANGE STAR";
    }

    @Override
    public String toJSON() {
        String baseJson = Mappable.super.toJSON();
        return String.format("%s, \"name\": \"%s\", \"usage\" : \"%s\"",
                baseJson, name, usage);
    }
}

class UtilityLine implements Mappable {
    private String name;
    private String utility;

    public UtilityLine(String name, String utility) {
        this.name = name;
        this.utility = utility;
    }

    @Override
    public String getLabel() {
        return name + " (" + utility + ")";
    }

    @Override
    public String getGeometryType() {
        return "LINE";
    }

    @Override
    public String getIconType() {
        return "GREEN DOTTED";
    }

    @Override
    public String toJSON() {
        String baseJson = Mappable.super.toJSON();
        return String.format("%s, \"name\" : \"%s\", \"utility\" : \"%s\"",
                baseJson, name, utility);
    }
}

public class challenge_17_1 {
    public static void main(String[] args) {
        Mappable building = new Building("Sakala keskus", "ENTERTAINMENT");
        Mappable utilityLine = new UtilityLine("Karamelli tänav", "FIBER_OPTIC");

        System.out.println("Building properties:");
        Mappable.printProperties(building);

        System.out.println("\nUtility Line properties:");
        Mappable.printProperties(utilityLine);
    }
}