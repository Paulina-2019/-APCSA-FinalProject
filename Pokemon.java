import java.util.ArrayList;

public class Pokemon
{
    // Copy over your code for the Pokemon class here
    private String imageP;
    // Private constants
    private static final int MAX_HEALTH = 100;
    private static final int MAX_MOVES = 4;
    private String name;
    private int health;
    private int currentmoveamt;
    ArrayList<Move> moves = new ArrayList<Move>();
    
    public Pokemon(String pName, int healthvalue){
        name = pName;
        health = healthvalue; 
        currentmoveamt = 0;
    }
    
    public Pokemon(String name, String image){
        this.name = name;
        imageP = image;
        health = MAX_HEALTH;
        currentmoveamt = 0;
    }
    
    // Write your Pokemon class here
    public String getName(){
        return name;
    }
    
    public int getHealth(){
        if(health < 0){
            return 0;
        }
        return health;
    }
    
    public Move getMove(int index){
        return moves.get(index);
    }
    
    public boolean hasFainted(){
        return health <= 0;
    }
    
    public void heal(int amt){
        health += amt;
        
        if(health > MAX_HEALTH){
            health = MAX_HEALTH;
        }
    }
    
    public boolean canLearnMoreMoves(){
        return moves.size() < MAX_MOVES;
    }
    
    public boolean learnMove(Move move){
        
        if(canLearnMoreMoves()){
            moves.add(move);
            return true;
        }
        else{
            return false;
        }
    }
    
    public void forgetMove(Move move){
        moves.remove(move);
    }

    // Modify the toString method to include the image in the String,
    // if there is one.
    public String toString(){
        if(imageP != null && imageP != ""){
            return name + " (Health: " + health + "/ 100) Image: " + imageP;
        }
        
        return name + " (Health: " + health + "/ 100)";
    }

    
    // Add the methods described in the exercise description
    public void setImage(String image){
        imageP = image;
    }

    public String getImage(){
        return imageP;
    }
    // Add the methods specified in the exercise description
    public ArrayList<Move> getMoves(){
        return moves;
    }
    
    public boolean knowsMove(Move move){
        for(Move m1 : moves){
            if(m1.equals(move)){
                return true;
            }
        }
        return false;
    }
    
    public boolean knowsMove(String moveName){
        for(Move move : moves){
            if((move.getName()).equals(moveName)){
                return true;
            }
        }
        return false;
    }
    
    public boolean attack(Pokemon opponent, Move move){
        if(this.knowsMove(move.getName())){
            opponent.health = opponent.getHealth() - move.getDamage();
            return true;
        }
        return false;
    }
    
    public boolean attack(Pokemon opponent, String moveName){
        if(this.knowsMove(moveName)){
            for(Move move: this.moves){
                if((move.getName()).equals(moveName)){
                    opponent.health = opponent.getHealth() - move.getDamage();
                    return true;
                }
            }
            
        }
        return false;
    }
    
}