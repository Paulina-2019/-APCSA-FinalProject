import java.util.ArrayList;

public class HealItems{
    private int healthBoost;
    
    private ArrayList<String> items;
    
    public HealItems(){
        items = new ArrayList<>();
        
        items.add("Fresh Water");
        items.add("Full Restore");
        items.add("Super Potion");
        items.add("Soda Pop");
    }
    
    public int useItem(String i){
        
        if(i.equals("Fresh Water")){
            healthBoost = 30;
            
        }
        else if(i.equals("Full Restore")){
            healthBoost = 100;
        }
        else if(i.equals("Super Potion")){
            healthBoost = 60;
        }
        else if(i.equals("Soda Pop")){
            healthBoost = 50;
        }
        else{
            System.out.println("Invalid item.");
            return -1;
        }
        
        items.remove(i);
        return healthBoost;
    }
    
    public void displayItems(){
        System.out.println("Available Items: ");
        
        for(int i = 0; i < items.size(); i++){
            System.out.println((i + 1) + ") " + items.get(i));
        }
    }
    
    public boolean hasItem(String e){
        for(String i : items){
            if(i.equals(e)){
                return true;
            }
        }
        return false;
    }
    
    public String getItem(int index){
        return items.get(index);
    }
    
}