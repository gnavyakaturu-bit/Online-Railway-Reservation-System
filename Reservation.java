package com.reservation;
public class Reservation {
    private final String pnr, passengerName, trainNumber, trainName, classType, journeyDate, sourceStation, destinationStation, bookedBy, status;
    public Reservation(String pnr,String passengerName,String trainNumber,String trainName,String classType,String journeyDate,String sourceStation,String destinationStation,String bookedBy,String status) {
        this.pnr=pnr; this.passengerName=passengerName; this.trainNumber=trainNumber; this.trainName=trainName; this.classType=classType; this.journeyDate=journeyDate; this.sourceStation=sourceStation; this.destinationStation=destinationStation; this.bookedBy=bookedBy; this.status=status;
    }
    public String getPnr(){return pnr;} public String getPassengerName(){return passengerName;} public String getTrainNumber(){return trainNumber;} public String getTrainName(){return trainName;} public String getClassType(){return classType;} public String getJourneyDate(){return journeyDate;} public String getSourceStation(){return sourceStation;} public String getDestinationStation(){return destinationStation;} public String getBookedBy(){return bookedBy;} public String getStatus(){return status;}
}
