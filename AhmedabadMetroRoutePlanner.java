import java.util.*;

class Edge {
    String destination;
    int distance;

    Edge(String destination, int distance) {
        this.destination = destination;
        this.distance = distance;
    }
}

class Graph {
    private final Map<String, List<Edge>> metroMap = new HashMap<>();

    public void addStation(String station) {
        metroMap.putIfAbsent(station, new ArrayList<>());
    }

    public void addConnection(String source, String destination, int distance) {
        metroMap.get(source).add(new Edge(destination, distance));
        metroMap.get(destination).add(new Edge(source, distance)); // bidirectional
    }

    public Map<String, Integer> dijkstra(String start, Map<String, String> previousStation) {
        Map<String, Integer> distances = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        for (String station : metroMap.keySet()) {
            distances.put(station, Integer.MAX_VALUE);
        }

        distances.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            for (Edge edge : metroMap.get(current)) {
                int newDist = distances.get(current) + edge.distance;
                if (newDist < distances.get(edge.destination)) {
                    distances.put(edge.destination, newDist);
                    previousStation.put(edge.destination, current);
                    pq.add(edge.destination);
                }
            }
        }
        return distances;
    }

    public List<String> getShortestPath(String source, String destination) {
        Map<String, String> previousStation = new HashMap<>();
        Map<String, Integer> distances = dijkstra(source, previousStation);

        List<String> path = new ArrayList<>();
        for (String at = destination; at != null; at = previousStation.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);

        if (distances.get(destination) == Integer.MAX_VALUE) {
            return Collections.emptyList();
        }
        return path;
    }

    public int getDistance(String source, String destination) {
        return dijkstra(source, new HashMap<>()).get(destination);
    }
}

public class AhmedabadMetroRoutePlanner {

    private static int calculateFare(int distance) {
        if (distance <= 5) return 10;
        else if (distance <= 15) return 20;
        else return 30;
    }

    public static void main(String[] args) {
        Graph metro = new Graph();

        // Stations
        metro.addStation("Thaltej");
        metro.addStation("Gurukul Road");
        metro.addStation("Paldi");
        metro.addStation("Old High Court");
        metro.addStation("Kalupur");
        metro.addStation("Vastral");

        // Connections (distance in KM)
        metro.addConnection("Thaltej", "Gurukul Road", 4);
        metro.addConnection("Gurukul Road", "Paldi", 3);
        metro.addConnection("Paldi", "Old High Court", 2);
        metro.addConnection("Old High Court", "Kalupur", 5);
        metro.addConnection("Kalupur", "Vastral", 6);

        String source = "Thaltej";
        String destination = "Vastral";

        List<String> route = metro.getShortestPath(source, destination);
        int totalDistance = metro.getDistance(source, destination);
        int fare = calculateFare(totalDistance);

        System.out.println("Ahmedabad Metro Route Planner");
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Shortest Route: " + route);
        System.out.println("Total Distance: " + totalDistance + " KM");
        System.out.println("Fare: ₹" + fare);
    }
}
