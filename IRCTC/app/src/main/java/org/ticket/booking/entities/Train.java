package org.ticket.booking.entities;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class Train {
    private String trainId;
    private String trainNo;
    private List<String> stations;
    private Map<String, String> stationTimes;
    private List<List<Integer>> seats;


    // constructors
    public Train(String trainId, String trainNo, List<String> stations, Map<String, String> stationTimes, List<List<Integer>> seats) {
        this.trainId = trainId;
        this.trainNo = trainNo;
        this.stations = stations;
        this.stationTimes = stationTimes;
        this.seats = seats;
    }
    public Train(){}

    // getters and setters


    public String getTrainId() {
        return trainId;
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public String getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public List<String> getStations() {
        return stations;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }

    public Map<String, String> getStationTimes() {
        return stationTimes;
    }

    public void setStationTimes(Map<String, String> stationTimes) {
        this.stationTimes = stationTimes;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    //methods
    public String getTrainInfo(){
        return String.format("TrainID: %s TrainNo: %s",trainId,trainNo);
    }


}
