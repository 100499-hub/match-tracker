package MatchTracker;

public class RankedMatch extends Match {
    private int points;

    public RankedMatch(String name, int kills, int deaths, int assists, boolean win, int points){
        super(name, kills, deaths, assists, win);
        this.points = points;
    }

    @Override
    public String toString() {
        String sign;
        if(this.isWin()){
            sign = "+";
        }
        else{
            sign = "-";
        }
        return "[Ranked] "+ super.toString() + " "  + sign + points + " points";
    }
}









