package OOP2;/*
Author: Azarya Silaen
 */

public class PlayerEsport {

    private String name;
    private String id;
    private double averageScore;
    private int totalGames;
    private int rank;
    private int age;


    public  void recalculateAv (double newScore) {
        double totalScore = averageScore*totalGames+newScore;
        totalGames++;
        averageScore = totalScore/totalGames;
    }

    //toString
    @Override
    public String toString() {
        return id + "\n" + name + "\n" + rank;
    }
    
    //equals
    public boolean equals (Object a) {
        PlayerEsport newPlayerEsport = (PlayerEsport)a;
        return this.id.equals(((PlayerEsport)a).getId());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    //Mutator/setter methods
    //always void
    public void setName(String name) {
        //verify
        this.name = name;
    }

    //accessor/getter methods
    public String getName() {
        return name;
    }

    //newbie
    public PlayerEsport(String name, String id, int age) {
        this.name = name;
        this.id = id;
        this.age = age;
        rank = 1;
        averageScore = 0;
        totalGames = 0;

    }

    //experience
    public PlayerEsport(String name, String id, double averageScore, int rank, int age, int totalGames) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.rank = rank;
        this.averageScore = averageScore;
        this.totalGames = totalGames;
    }

}
