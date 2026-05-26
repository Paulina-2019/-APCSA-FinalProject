public class Move
{
    // Copy over your Move class into here
    private static final int MAX_DAMAGE = 25;
    private int damage;
    private String name;
    // Write your implementation of the Move class here
    public Move(String move, int damageamt){
        if(damageamt > MAX_DAMAGE){
            damage = MAX_DAMAGE;
            
        }
        damage = damageamt;
        name = move;
        
    }
    
    public String getName(){
        return name;
    }
    
    public int getDamage(){
        return damage;
    }
    
    public String toString(){
        return name + " (" + damage + " damage)";
        
    }
    
    public boolean equals(Move other){
        return name == other.getName();
    }
    
}