package com.poptsov.discordbotse.model;

import java.util.ArrayList;
import java.util.List;

public class StrongSignals {


    private Long id;

    private String gpsCoordinates;


    private List<String> players = new ArrayList<>();

    protected StrongSignals() {
    }

    public StrongSignals(String gpsCoordinates) {
        this.gpsCoordinates = gpsCoordinates;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGpsCoordinates() {
        return gpsCoordinates;
    }

    public void setGpsCoordinates(String gpsCoordinates) {
        this.gpsCoordinates = gpsCoordinates;
    }

    public List<String> getPlayers() {
        return players;
    }

    public void setPlayers(List<String> players) {
        this.players = players;
    }

    public void addPlayer(String player) {
        this.players.add(player);
    }
}
