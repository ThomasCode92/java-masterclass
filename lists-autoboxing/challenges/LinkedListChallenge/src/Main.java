import java.util.LinkedList;

public class Main {

    public static void main(String[] args) {

        var placesToVisit = new LinkedList<Place>();

        var adelaide = new Place("Adelaide", 1374);
        addPlace(placesToVisit, adelaide);
        addPlace(placesToVisit, new Place("adelaide", 1374));
        addPlace(placesToVisit, new Place("Brisbane", 917));
        addPlace(placesToVisit, new Place("Perth", 3923));
        addPlace(placesToVisit, new Place("Alice Springs", 2771));
        addPlace(placesToVisit, new Place("Darwin", 3972));
        addPlace(placesToVisit, new Place("Melbourne", 877));

        placesToVisit.addFirst(new Place("Sydney", 0));

        System.out.println(placesToVisit);
    }

    private static void addPlace(LinkedList<Place> places, Place place) {
        if (places.contains(place)) {
            System.out.println(place + " is already included as a destination");
            return;
        }

        for (var p : places) {
            if (p.name().equalsIgnoreCase(place.name())) {
                System.out.println(place + " is already included as a destination");
                return;
            }
        }

        // insert place in order of distance
        int matchedIndex = 0;
        for (var p : places) {
            if (place.distance() < p.distance()) {
                places.add(matchedIndex, place);
                return;
            }

            matchedIndex++;
        }

        places.add(place);
    }
}
