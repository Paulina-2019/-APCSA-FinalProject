import java.util.ArrayList;

public class PokemonTrainer
{
    // private constants
    private static final int MAX_POKEMON = 2;
    private String ptName;
    ArrayList<Pokemon> pokemonT = new ArrayList<Pokemon>();
    
    public PokemonTrainer(String name){
        ptName = name;
    }
    
    // Write your PokemonTrainer class here
    /*
    * Adds Pokemon p to the PokemonTrainer's collection of Pokemon.
    * A Player is only allowed MAX_POKEMON Pokemon, so this method
    * will return true if there was room for the new Pokemon and
    * it was successfully added, false if there was no room for the
    * new Pokemon.
    */
    
    public ArrayList<Pokemon> getPokemons(){
        return pokemonT;
    }
    
    
    
    public boolean addPokemon(Pokemon p){
        if(pokemonT.size() < MAX_POKEMON){
            pokemonT.add(p);
            return true;
        }
        return false;
    }

    /*
     * Returns true if all of the PokemonTrainer's Pokemon
     * have fainted, false otherwise.
     */
    public boolean hasLost(){
        for(Pokemon p: pokemonT){
            if(p.getHealth() > 0){
                return false;
            }
        }
        return true;
    }
    
    /*
     * Returns the first Pokemon that has not yet fainted
     * from this PokemonTrainer's collection of Pokemon.
     * If every Pokemon has fainted, this method returns null.
     */
    public Pokemon getNextPokemon(){
        for(Pokemon p: pokemonT){
            if(p.getHealth() != 0){
                return p;
            }
        }
        return null;
    }
    
    // Returns this PokemonTrainer's name
    public String toString(){
        return "Pokemon Trainer: " + ptName;
    }
}