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
       return name + " Weight:" + weight + " Health:" + health + " Hunger:" + hunger + " Energy:" + energy + " Happiness:" + happiness + " Sadness:" + sadness + " Employment:" + hasJob + " Alive:" + isAlive + " IQ:" + iq;
    }

    public int getWeight() {
        return weight;
    }

    public int getHealth() {
        return health;
    }

    public int getHunger() {
        return hunger;
    }

    public int getEnergy() {
        return energy;
    }
    
    public boolean isHappiness() {
        return happiness;
    }

    public boolean isSadness() {
        return sadness;
    }

    public boolean isHasJob() {
        return hasJob;
    }

    public boolean isAlive() {

        return isAlive;
    }

    public int getIq() {
        return iq;
    }




    public static final int foodValue = 20;

    public void feed(int foodValue){
        hunger -= foodValue;
        if (hunger < 0){
            hunger = 0;
        }
    }


    public static final int playtime = 20;

    public void play(){
        energy -= playtime;
        if (energy <= 0){
            isAlive = false;
        }
        happiness = true;

    }


    public static final int sleepy = 40;

    public void sleep(){
        energy += sleepy;
        hunger -= sleepy/2;
        if (hunger >= 100){
            isAlive = false;
        }

    }

    public static final int ignorep = 20;
    
    public void ignore(){
        energy -= ignorep;
        if (energy <= 0){
            isAlive = false;
        }
        hunger += ignorep;
        if (hunger >= 100){
            isAlive = false;
        }
        sadness = true;

    }



    public void getajob(){
        hasJob = true;

    }

    public static final int damage = 20;

    public void winfight(){
        happiness = true;
        health -= damage;
        if (health <= 0){
            isAlive = false;
        }
        energy -= damage;
        if (energy <= 0){
            isAlive = false;
        }

    }

    public static final int brutaldamage = 70;
    public void losefight(){
        happiness = false;
        health -= brutaldamage;
        if (health <= 0){
            isAlive = false;
        }
        energy -= brutaldamage;
        if (energy <= 0){
            isAlive = false;
        }
    }

    //public void schooling

    //public void bubblebath

    //public void trickshot(boolean)











}