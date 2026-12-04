public class tomodachi {
    private String name;
    private int weight;
    private int health;
    private int hunger;
    private int energy;
    private boolean happiness;
    private boolean sadness;
    private boolean hasJob;
    private boolean isAlive;
    private int iq;
    
    public tomodachi(String name){
        this.name = name;
        weight = 67;
        health = 100;
        hunger = 0;
        energy = 100;
        happiness = true;
        sadness = false;
        hasJob = false;
        isAlive = true;
        iq = 100;

    }
    
    public String toString(){
       return name + " Weight:" + weight + " Health:" + health + " Hunger:" + hunger + " Energy:" + energy + " Happiness:" + happiness + " Sadness:" + sadness;
    }
    
}