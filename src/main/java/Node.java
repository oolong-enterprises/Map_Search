public class Node {
    private String name;
    private String destinationName;
    private int distance;
    private int outdoorDistance;

    public Node(String name, String destinationName, int distance, int outdoorDistance) {
        this.name = name;
        this.destinationName = destinationName;
        this.distance = distance;
        this.outdoorDistance = outdoorDistance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDestinationName() {
        return destinationName;
    }

    public void setDestinationName(String destinationName) {
        this.destinationName = destinationName;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public int getOutdoorDistance() {
        return outdoorDistance;
    }

    public void setOutdoorDistance(int outdoorDistance) {
        this.outdoorDistance = outdoorDistance;
    }

    @Override
    public String toString() {
        return "Node{" +
                "name='" + name + '\'' +
                ", destinationName='" + destinationName + '\'' +
                ", distance=" + distance +
                ", outdoorDistance=" + outdoorDistance +
                '}';
    }
}
