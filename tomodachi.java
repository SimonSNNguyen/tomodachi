public class tomodachi {
    private String name;
    private int weight;
    private int health;
    private int hunger;
    private int energy;
    private boolean happiness;
    private boolean sadness;
    
    public tomodachi(String name){
        this.name = name;
        weight = 67;
        health = 100;
        hunger = 0;
        energy = 100;
        happiness = true;
        sadness = false;
    }
    
    public String toString(){
       return name + " Weight:" + weight + " Health:" + health + " Hunger:" + hunger + " Energy:" + energy + " Happiness:" + happiness + " Sadness:" + sadness;
    }
    
}