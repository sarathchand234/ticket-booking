package org.ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.ticket.booking.entities.Train;
import org.ticket.booking.entities.User;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class TrainService {

    private static final ObjectMapper OM = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private static final String train_path =  "app/src/main/java/localdb/trains.json";
    List<Train> trainList;


    // constructor
    public TrainService() {
        try {
            loadTrains();   // Load trains when service is created
        } catch (IOException e) {
            System.out.println("Failed to load trains data");
        }
    }

    public boolean bookSeatByUserChoice(Train train, int row, int col) {

        List<List<Integer>> seats = train.getSeats();

        if (row < 0 || row >= seats.size()
                || col < 0 || col >= seats.get(row).size()) {
            System.out.println("Invalid seat selection");
            return false;
        }

        if (seats.get(row).get(col) == 1) {
            System.out.println("Seat already booked");
            return false;
        }

        seats.get(row).set(col, 1); // book seat
        return true;
    }


    public void saveTrains() throws IOException {
        File file = new File(train_path);
        OM.writeValue(file, trainList);
    }

    public boolean freeSeat(Train train, int row, int col) {

        List<List<Integer>> seats = train.getSeats();

        if (row < 0 || row >= seats.size()
                || col < 0 || col >= seats.get(row).size()) {
            return false;
        }

        seats.get(row).set(col, 0); // free seat
        return true;
    }



    public List<Train> loadTrains() throws IOException {

        // Create File object pointing to trains.json
        File trainsFile = new File(train_path);

        // Read JSON file and convert it into List<Train>
        // TypeReference is required for generic types like List<Train>
        trainList =  OM.readValue(
                trainsFile,
                new TypeReference<List<Train>>() {}
        );
        return trainList;
    }

    public List<Train> searchTrains(String source,String Destination){   // filters trains in trainslist based on predicate
        return trainList.stream().filter(train -> validTrain(train,source,Destination)).collect(Collectors.toUnmodifiableList());
    }
    private Boolean validTrain(Train train,String s, String D){    // returns true or false makes if train is there or not
        List<String> stationOrder = train.getStations();
        int sourceIndex  =  stationOrder.indexOf(s.toLowerCase());
        int destinationIndex = stationOrder.indexOf(D.toLowerCase());
        return sourceIndex != -1 && destinationIndex != -1 && sourceIndex<destinationIndex;
    }






}
