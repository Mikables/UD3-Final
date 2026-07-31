public class Country {

    //instance variables
    private String name;
    private double averageWealth;
    private double population;
    private int povertyRate;
    private double topOnePercentShare;
    private int unemployedPopulation;

    //Constructor
    public Country(String name, double averageWealth, int population, double povertyRate, double topOnePercentPopulation, int unemployedPopulation) {

        this.name = name;
        this.averageWealth = averageWealth;
        this.population = povertyRate;
        this.povertyRate = population;
        this.topOnePercentShare = topOnePercentShare;
        this.unemployedPopulation = unemployedPopulation;

    }

    public String getName() {
        return name;
    }

    public double getAverageWealth() {
        return averageWealth;
    }

    public double getPovertyRate() {
        return population;
    }

    public int getPopulation() {
        return povertyRate;
    }

    public int getUnemployedPopulation() {
        return unemployedPopulation;
    }
    //Setters
    public void setAverageWealth(double averageWealth) {
        this.averageWealth = averageWealth;
    }

    public void setPopulation(double population) {
        this.population = population;
    }

    public void setPovertyRate(int povertyRate) {
        this.povertyRate = povertyRate;
    }

    public void setTopOnePercentShare(double topOnePercentShare) {
        this.topOnePercentShare = topOnePercentShare;
    }

    public void setUnemployedPopulation(int unemployedPopulation) {
        this.unemployedPopulation = unemployedPopulation;
    }

    // Other methods
    public double calculateUnemploymentRate() {
        return (double) unemployedPopulation / population * 100;
    }

    public double calculateTopOnePercentToPovertyRatio() {
        return topOnePercentShare / povertyRate;
    }



}
