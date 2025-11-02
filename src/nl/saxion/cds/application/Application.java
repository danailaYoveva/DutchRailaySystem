package nl.saxion.cds.application;

import nl.saxion.app.SaxionApp;
import nl.saxion.cds.collection.City;
import nl.saxion.cds.collection.SaxArrayList;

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

    public static void main(String[] args) {
        SaxionApp.start(new Application(), 680,790);
    }

    @Override
    public void run() {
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
        SaxionApp.setBorderColor(Color.black);

        for(City city : stationsWithCoordinates){
            int x = city.getX();
            int y = city.getY();

            SaxionApp.drawCircle(x, y, 3);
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
        return tracks;
    }

    //TODO formulas from gemini
    private static double calculateXCoordinate(Coordinate coordinate){
        return (coordinate.longitude() - LON_MIN) / (LON_MAX - LON_MIN) * (X_MAX_PIXEL - X_MIN_PIXEL) + X_MIN_PIXEL;
    }

    private static double calculateYCoordinate(Coordinate coordinate){
        return (1.0 - (coordinate.latitude() - LAT_MIN) / (LAT_MAX - LAT_MIN)) * (Y_MAX_PIXEL - Y_MIN_PIXEL) + Y_MIN_PIXEL;
    }

}
