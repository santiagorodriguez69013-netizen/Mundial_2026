package com.mundial2026.model;

import java.util.List;

public class Team {
    public String country;
    public String confederation;
    public String group;
    public List<Player> players;

    public Team() {}

    public Team(String country, String confederation, String group, List<Player> players) {
        this.country = country;
        this.confederation = confederation;
        this.group = group;
        this.players = players;
    }
}
