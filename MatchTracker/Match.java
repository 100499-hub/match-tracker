package MatchTracker;

public class Match {
    private String name;
    private int kills;
    private int deaths;
    private int assists;
    private boolean win;

    public Match(String name, int kills, int deaths, int assists, boolean win){
        this.name = name;
        this.kills = kills;
        this.deaths = deaths;
        this.assists = assists;
        this.win = win;
    }

    public boolean isWin(){
        return win;
    }

    public double getKda(){
        if(deaths == 0){
            return kills + assists;
        }
        else{
            return (double)(kills + assists)/deaths;
        }
    }

    public String getName(){
        return name;
    }

    public int getKills(){
        return kills;
    }

    public int getDeaths(){
        return deaths;
    }

    public int getAssists(){
        return assists;
    }


    @Override
    public String toString() {
        String result;
        if(win){
            result = "Win";
        }
        else{
            result = "Lost";
        }
        return result + " - " + name  + " " + kills + "/" + deaths + "/" + assists   + " (KDA " + String.format("%.2f", getKda()) + ")";
    }
}
