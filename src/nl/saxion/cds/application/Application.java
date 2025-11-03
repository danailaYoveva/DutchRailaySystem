package nl.saxion.cds.application;

import nl.saxion.app.SaxionApp;
import nl.saxion.cds.collection.*;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Application implements Runnable {
    private static final int X_MIN_PIXEL = 0;
    private static final int X_MAX_PIXEL = 670;
    private static final int Y_MIN_PIXEL = 0;
    private static final int Y_MAX_PIXEL = 750;

    private static final double LON_MIN = 3.3;
    private static final double LON_MAX = 7.5;
    private static final double LAT_MIN = 50.75;
    private static final double LAT_MAX = 53.5;

    private static SaxArrayList<Station> everyStation = new SaxArrayList<>();
    private static SaxArrayList<Track> everyTrack = new SaxArrayList<>();
    private static SaxGraph<String> graphOfTheWholeMap = new SaxGraph<>(everyTrack.getSize());

    public static void main(String[] args) {
        SaxionApp.start(new Application(), 680,790);
    }

    @Override
    public void run() {
        drawMapWithElements();
        graphOfTheWholeMap = fillTheGraphWithTracks();

        while (true){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Please choose a service ->");
            System.out.println("1. See information about a station.");
            System.out.println("2. Shortest route between 2 stations.");
            System.out.println("3. Shortest round trip.");
            System.out.println("4. See the minimum number of rail connections needed so that you can get from one station to another.");
            System.out.println("5. Exit.");
            System.out.println("Type in number of service: ");
            int input = scanner.nextInt();;

            if(input == 1){
                scanner.nextLine();
                System.out.println("Please fill in part of the name of the station: ");
                String name = scanner.nextLine();
                SaxArrayList<Station> results = findStation(name);

                if (results.getSize() == 0) {
                    System.out.println("No stations starting with "+ name);
                    return;
                }

                Station selectedStation = null;
                if (results.getSize() == 1) {
                    selectedStation = results.getElementAt(0);
                }

                else {
                    System.out.println("Multiple stations found. Please select by number: ");

                    for (int i = 0; i < results.getSize(); i++) {
                        System.out.println(((i + 1) + ". " + results.getElementAt(i).name()));
                    }


                    int choice = -1;
                    while (choice < 1 || choice > results.getSize()) {
                        System.out.println("Enter number:");
                        choice = scanner.nextInt();
                    }

                    selectedStation = results.getElementAt(choice - 1);
                }

                if (selectedStation != null) {
                    System.out.println("Code: " + selectedStation.code());
                    System.out.println("Name: " + selectedStation.name());
                    System.out.println("Type: " + selectedStation.type());
                }

            } else if (input == 2) {
                scanner.nextLine();
                System.out.println("Please fill in code of starting station: ");
                String startStationCode = scanner.nextLine();
                if (getStation(startStationCode) == null) {
                    System.out.println("no");
                    return;
                }
                System.out.println("Please fill in code of station which you want to go to:");
                String endStationCode = scanner.nextLine();
                if (getStation(endStationCode) == null) {
                    System.out.println("no");
                    return;
                }
                findShortestRouteBetweenTwoStations(startStationCode, endStationCode);
            } else if (input == 3) {
                scanner.nextLine();

                SaxList<String> userInput = new SaxList<>();
                System.out.println("Please fill in codes of stations you want to visit in order, separated by spaces: ");

                String line = scanner.nextLine();
                String[] codes = line.split(" ");
                for (String code : codes) {
                    userInput.addElement(code);
                }
                findRoundTrip(userInput);
            } else if (input == 4) {
                System.out.println("Look at the map!");
                getMinimumRailConnections();
            } else if (input == 5){
                System.out.println("Bye!");
                SaxionApp.quit();
                break;
            }

        }

    }

    private static SaxArrayList<Station> CSVReaderStations() {
        SaxArrayList<Station> stations = new SaxArrayList<>();
        try{
            Scanner fileReader = new Scanner(new File("resources/stations.csv"));
            fileReader.nextLine();

            while (fileReader.hasNext()){
                String lineInFile = fileReader.nextLine();
                String[] lineParts = lineInFile.split(",");
                //code,name,type,latitude,longitude
                String code  = lineParts[0];
                String name = lineParts[1];
                String type = lineParts[2];
                double latitude = Double.parseDouble(lineParts[3]);
                double longitude = Double.parseDouble(lineParts[4]);
                
                Coordinate coordinate = new Coordinate(code, latitude, longitude);
                Station station = new Station(code, name, type, coordinate);
                stations.addElement(station);
            }
            fileReader.close();
        } catch (FileNotFoundException ex){
            System.err.println("Cannot find CSV file: " + ex);
        }
        everyStation = stations;
        return stations;
    }

    private static SaxArrayList<Track> CSVReaderTracks() {
        SaxArrayList<Track> tracks = new SaxArrayList<>();
        try{
            Scanner fileReader = new Scanner(new File("resources/tracks.csv"));
            fileReader.nextLine();

            while (fileReader.hasNext()){
                String lineInFile = fileReader.nextLine();
                String[] lineParts = lineInFile.split(",");
                //from,to,cost,length
                String from  = lineParts[0];
                String to = lineParts[1];
                int cost = Integer.parseInt(lineParts[2]);
                double length = Double.parseDouble(lineParts[3]);

                Track track = new Track(from, to, cost, length);
                tracks.addElement(track);
            }
            fileReader.close();
        } catch (FileNotFoundException ex){
            System.err.println("Cannot find CSV file: " + ex);
        }
        everyTrack = tracks;
        return tracks;
    }

    //TODO formulas from gemini
    private static double calculateXCoordinate(Coordinate coordinate){
        return (coordinate.longitude() - LON_MIN) / (LON_MAX - LON_MIN) * (X_MAX_PIXEL - X_MIN_PIXEL) + X_MIN_PIXEL;
    }

    private static double calculateYCoordinate(Coordinate coordinate){
        return (1.0 - (coordinate.latitude() - LAT_MIN) / (LAT_MAX - LAT_MIN)) * (Y_MAX_PIXEL - Y_MIN_PIXEL) + Y_MIN_PIXEL;
    }

    private static void drawMapWithElements(){
        SaxArrayList<City> stationsWithCoordinates = new SaxArrayList<>();

        for(Station station : CSVReaderStations()){
            Coordinate coordinate = station.coordinate();
            int x = (int) calculateXCoordinate(coordinate);
            int y = (int) calculateYCoordinate(coordinate);
            City city = new City(station.code(), x, y);
            stationsWithCoordinates.addElement(city);
        }

        SaxionApp.drawImage("resources/Nederland.png", 0, 0, 670, 750);

        SaxionApp.setBorderColor(Color.WHITE);

        for(Track track : CSVReaderTracks()){
            String from = track.from();
            String to = track.to();

            int x1 = 0, y1 = 0, x2 = 0, y2 = 0;

            for(City city : stationsWithCoordinates){
                if(city.getName().equals(from)){
                    x1 = city.getX();
                    y1 = city.getY();
                }
                if (city.getName().equals(to)){
                    x2 = city.getX();
                    y2 = city.getY();
                }
            }

            SaxionApp.drawLine(x1, y1, x2, y2);
        }

        SaxionApp.setFill(Color.WHITE);
        SaxionApp.setBorderColor(Color.gray);

        for(City city : stationsWithCoordinates){
            int x = city.getX();
            int y = city.getY();

            SaxionApp.drawCircle(x, y, 3);
        }
    }

    private static SaxGraph<String> fillTheGraphWithTracks(){
        SaxGraph<String> res = new SaxGraph<>(everyTrack.getSize() + 1);

        for(Track track : everyTrack){
            res.addEdge(track.from(), track.to(), track.distance());
        }

        return res;
    }

    private static SaxArrayList<Station> findStation(String name){
        SaxArrayList<Station> result = new SaxArrayList<>();
        for(Station station: everyStation){
            if(station.name().toLowerCase().contains(name.toLowerCase())){
                result.addElement(station);
            }
        }
        return result;
    }

    private static Station getStation(String code){
        for(Station st: everyStation){
            if(st.code().equals(code)){
                return st;
            }
        }
        return null;
    }

    private static SaxGraph.Estimator<String> manhattanEstimator(){
        return (currentCode, targetCode) -> {
            Station currentStation = getStation(currentCode);
            Station targetStation = getStation(targetCode);

            double currentLon = currentStation.coordinate().longitude();
            double currentLat = currentStation.coordinate().latitude();
            double targetLon = targetStation.coordinate().longitude();
            double targetLat = targetStation.coordinate().latitude();

            return Math.abs(currentLon - targetLon) + Math.abs(currentLat - targetLat);
        };
    }

    private static void findShortestRouteBetweenTwoStations(String codeStart, String codeEnd) {
        SaxList<SaxGraph<String>.DirectedEdge> result = graphOfTheWholeMap
                .shortestPathAStar(codeStart, codeEnd, manhattanEstimator());

        double totalDistance = 0.0;
        if (result == null || result.getSize() == 0) {
            System.out.println("No route found between " + codeStart + " and " + codeEnd + ".");
            return;
        }

        SaxionApp.setBorderColor(Color.RED);

        for (SaxGraph<String>.DirectedEdge edge : result) {
            String fromCode = edge.from();
            String toCode = edge.to();
            double weight = edge.weight();
            totalDistance += weight;

            Station fromStation = getStation(fromCode);
            Station toStation = getStation(toCode);

            if (fromStation != null && toStation != null) {
                int x1 = (int) calculateXCoordinate(fromStation.coordinate());
                int y1 = (int) calculateYCoordinate(fromStation.coordinate());
                int x2 = (int) calculateXCoordinate(toStation.coordinate());
                int y2 = (int) calculateYCoordinate(toStation.coordinate());

                SaxionApp.drawLine(x1, y1, x2, y2);
            }
        }
        System.out.println("Total distance from " + codeStart + " to " + codeEnd + ": " + totalDistance);
    }

    private static void findRoundTrip(SaxList<String> stationCodes){
        SaxQueue<SaxList<SaxGraph<String>.DirectedEdge>> tripRoutes = graphOfTheWholeMap.roundTrip(stationCodes, manhattanEstimator());

        SaxionApp.setBorderColor(Color.RED);

        double totalDistance = 0.0;
        for (SaxList<SaxGraph<String>.DirectedEdge> edge : tripRoutes) {
            for (SaxGraph<String>.DirectedEdge directedEdge : edge) {
                String fromCode = directedEdge.from();
                String toCode = directedEdge.to();
                double weight = directedEdge.weight();
                totalDistance += weight;
                Station fromStation = getStation(fromCode);
                Station toStation = getStation(toCode);

                if (fromStation != null && toStation != null) {
                    int x1 = (int) calculateXCoordinate(fromStation.coordinate());
                    int y1 = (int) calculateYCoordinate(fromStation.coordinate());
                    int x2 = (int) calculateXCoordinate(toStation.coordinate());
                    int y2 = (int) calculateYCoordinate(toStation.coordinate());

                    SaxionApp.drawLine(x1, y1, x2, y2);}
            }
        }
        System.out.println("Total distance of round trip: " + totalDistance);
    }

    private static void getMinimumRailConnections(){
        SaxGraph<String> mcst = graphOfTheWholeMap.minimumCostSpanningTree();

        SaxionApp.setBorderColor(Color.green);

        double totalWeight = mcst.getTotalWeight();
        System.out.println("Total weight of minimum cost spanning tree: " + totalWeight);

        for (SaxGraph<String>.DirectedEdge edge : mcst.getEdges()) {
            String fromCode = edge.from();
            String toCode = edge.to();

            Station fromStation = getStation(fromCode);
            Station toStation = getStation(toCode);

            if (fromStation != null && toStation != null) {
                int x1 = (int) calculateXCoordinate(fromStation.coordinate());
                int y1 = (int) calculateYCoordinate(fromStation.coordinate());
                int x2 = (int) calculateXCoordinate(toStation.coordinate());
                int y2 = (int) calculateYCoordinate(toStation.coordinate());

                SaxionApp.drawLine(x1, y1, x2, y2);
            }
        }
    }

}
