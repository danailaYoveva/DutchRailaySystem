package nl.saxion.cds.application;

import nl.saxion.cds.collection.SaxArrayList;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        SaxArrayList<Station> stationSaxArrayList = CSVReaderStations();
        for(Station st: stationSaxArrayList){
            System.out.println(st.toString());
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
}
