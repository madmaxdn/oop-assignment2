public class Stats {
    private int wins;
    private int losses;
    public Stats(int wins,int losses){
        if(wins<0){throw new IllegalArgumentException("Invalid number of wins");}
        else{this.wins=wins;}
        if(losses<0){throw new IllegalArgumentException("Invalid number of losses");}
        else{this.losses=losses;}}
    public int getWins(){
        return wins;
    }
    public int getLosses(){
        return losses;
    }
    public void addWin(){
        wins++;
    }
    public void addLosses(){
        losses++;
    }
    public int getTotalCompetitions(){
        return wins+losses;
    }
    @Override
    public String toString(){
       return "Wins: "+wins+"\nLosses: "+losses+"\nTotal competitions: "+getTotalCompetitions();
    }

}
