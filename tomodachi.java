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



    public void setName(String name){
        this.name = name;
    }
    public tomodachi(){
        this("Pet");
    }


    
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



    //eating method
    public static final int foodValue = 20;

    public void feed(){
        hunger -= foodValue;
        if (hunger < 0){
            hunger = 0;
        }
        weight += foodValue;
        if (weight <= 0 || weight >= 500){
            isAlive = false;
        }
    }

    //playing method

    public static final int playtime = 20;

    public void play(){
        energy -= playtime;
        if (energy <= 0){
            isAlive = false;
        }
        happiness = true;
        sadness = false;
        weight -= playtime;
        if (weight <= 0 || weight >= 500){
            isAlive = false;
        }

    }

    //sleeping method

    public static final int sleepy = 40;

    public void sleep(){
        energy += sleepy;
        hunger += sleepy/2;
        if (hunger >= 100){
            isAlive = false;
        }

    }

    //neglecting method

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
        happiness = false;
        weight -= ignorep;
        if (weight <= 0 || weight >= 500){
            isAlive = false;
        }

    }


    //job methods

    public void getajob(){
        hasJob = true;

    }

    public void loseajob(){
        hasJob = false;
    }


    //fightining method
    public static final int damage = 20;

    public void winfight(){
        happiness = true;
        sadness = false;
        health -= damage;
        if (health <= 0){
            isAlive = false;
        }
        energy -= damage;
        if (energy <= 0){
            isAlive = false;
        }
        iq -= 10;

    }

    public static final int brutaldamage = 70;
    public void losefight(){
        happiness = false;
        sadness = true;
        health -= brutaldamage;
        if (health <= 0){
            isAlive = false;
        }
        energy -= brutaldamage;
        if (energy <= 0){
            isAlive = false;
        }
        iq -= 30;
    }

    //school method

    public static final int brainpower = 20;

    public void schooling(){
        iq += 20;
        sadness = true;
        happiness = false;

    }

    //showering method
    public static final int bathing = 10;
    public void bubblebath(){
        health += bathing;
        energy += bathing;
        sadness = true;
        happiness = false;
    }

    //trickshot method
    
    public void trickshotlanded(){
        happiness = true;
        sadness = false;
        energy -= 30;
        if (energy <= 0){
            isAlive = false;
        }
    }

    public void trickshotmissed(){
        happiness = false;
        sadness = true;
        energy -= 40;
        if (energy <= 0){
            isAlive = false;
        }
    }











}