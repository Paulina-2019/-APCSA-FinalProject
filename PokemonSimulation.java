public class PokemonSimulation extends ConsoleProgram
{
    private PokemonImages images = new PokemonImages();
    
    public void run()
    {
        // Start here!
        System.out.println("Welcome the Pokemon Simulator! ");
        
        System.out.println(" ");
        
        System.out.println("Set up first Pokemon Trainer: ");
        String pt1Name = readLine("Trainer, what is your name? ");
        PokemonTrainer pt1 = new PokemonTrainer(pt1Name);
        System.out.println("Hello " + pt1Name + "!");
        
        System.out.println(" ");
        
        System.out.println("Choose your first pokemon");
        String p1Name = readLine("Enter the name of your pokemon: ");
        Pokemon p1 = new Pokemon(p1Name,100);
        pt1.addPokemon(p1);
        String p1Img = images.getPokemonImage(p1Name);
        System.out.println("You chose:\n" + p1Img);
        System.out.println(p1);
        System.out.println(" ");
        
        boolean newMove = readBoolean("Would you like to teach " + p1Name + " a new move? ");
        while(newMove && p1.canLearnMoreMoves()){
            String moveName = readLine("Enter the name of the move: ");
            int moveDmg = readInt("How much damage does this move do? ");
            Move p1m = new Move(moveName, moveDmg);
            p1.learnMove(p1m);
            System.out.println(p1Name + " learned " + moveName + " (" + moveDmg + " Damage)");
            System.out.println(" ");
            if(p1.canLearnMoreMoves()){
                newMove = readBoolean("Would you like to teach " + p1Name + " a new move? ");
            }
        }
        System.out.println(p1Name + " has learned all of their moves");
        
        System.out.println(" ");
        
        System.out.println("Choose your second pokemon");
        String p2Name = readLine("Enter the name of your pokemon: ");
        Pokemon p2 = new Pokemon(p2Name,100);
        pt1.addPokemon(p2);
        String p2Img = images.getPokemonImage(p2Name);
        System.out.println("You chose:\n" + p2Img);
        System.out.println(p2);
        System.out.println(" ");
        
        boolean new2Move = readBoolean("Would you like to teach " + p2Name + " a new move? ");
        while(new2Move && p2.canLearnMoreMoves()){
            String move2Name = readLine("Enter the name of the move: ");
            int move2Dmg = readInt("How much damage does this move do? ");
            Move p2m = new Move(move2Name, move2Dmg);
            p2.learnMove(p2m);
            System.out.println(p2Name + " learned " + move2Name + " (" + move2Dmg + " Damage)");
            System.out.println(" ");
            if(p2.canLearnMoreMoves()){
                new2Move = readBoolean("Would you like to teach " + p2Name + " a new move? ");
            }
        }
        System.out.println(p2Name + " has learned all of their moves");
        System.out.println(" ");
        System.out.println("-----------------------------------------------");
        
        System.out.println("Set up second Pokemon Trainer: ");
        String pt2Name = readLine("Trainer, what is your name? ");
        PokemonTrainer pt2 = new PokemonTrainer(pt2Name);
        System.out.println("Hello " + pt2Name + "!");
        
        System.out.println(" ");
        
        System.out.println("Choose your first pokemon");
        String p3Name = readLine("Enter the name of your pokemon: ");
        Pokemon p3 = new Pokemon(p3Name,100);
        pt2.addPokemon(p3);
        String p3Img = images.getPokemonImage(p3Name);
        System.out.println("You chose:\n" + p3Img);
        System.out.println(p3);
        System.out.println(" ");
        
        boolean new3Move = readBoolean("Would you like to teach " + p3Name + " a new move? ");
        while(new3Move && p3.canLearnMoreMoves()){
            String move3Name = readLine("Enter the name of the move: ");
            int move3Dmg = readInt("How much damage does this move do? ");
            Move p3m = new Move(move3Name, move3Dmg);
            p3.learnMove(p3m);
            System.out.println(p3Name + " learned " + move3Name + " (" + move3Dmg + " Damage)");
            System.out.println(" ");
            if(p3.canLearnMoreMoves()){
                new3Move = readBoolean("Would you like to teach " + p3Name + " a new move? ");
            }
        }
        System.out.println(p3Name + " has learned all of their moves");
        System.out.println(" ");
        
        System.out.println("Choose your second pokemon");
        String p4Name = readLine("Enter the name of your pokemon: ");
        Pokemon p4 = new Pokemon(p4Name,100);
        pt2.addPokemon(p4);
        String p4Img = images.getPokemonImage(p4Name);
        System.out.println("You chose:\n" + p4Img);
        System.out.println(p4);
        System.out.println(" ");
        
        boolean new4Move = readBoolean("Would you like to teach " + p4Name + " a new move? ");
        while(new4Move && p4.canLearnMoreMoves()){
            String move4Name = readLine("Enter the name of the move: ");
            int move4Dmg = readInt("How much damage does this move do? ");
            Move p4m = new Move(move4Name, move4Dmg);
            p4.learnMove(p4m);
            System.out.println(p4Name + " learned " + move4Name + " (" + move4Dmg + " Damage)");
            System.out.println(" ");
            if(p4.canLearnMoreMoves()){
                new4Move = readBoolean("Would you like to teach " + p4Name + " a new move? ");
            }
        }
        System.out.println(p4Name + " has learned all of their moves");
        System.out.println(" ");
        System.out.println("---------------------------------------------------");
        
        System.out.println("3, 2, 1!");
        System.out.println("The battle begins!");
        
        Pokemon active1 = p1;
        Pokemon active2 = p3;
        HealItems hI1 = new HealItems();
        HealItems hI2 = new HealItems();
        
        System.out.println(pt1Name + "'s active pokemon: " + p1Name);
        System.out.println(pt2Name + "'s active pokemon: " + p3Name);
        
        while(true){
            System.out.println(pt1Name + "'s turn!");
            System.out.println("1. Attack");
            System.out.println("2. Heal Pokemon");
            int choice = readInt("Chose an action: ");
            
            if(choice == 1){
                System.out.println(active1.getMoves());
                int movenum = readInt("Chose your pokemon's move(1-4): ");
            
                while(movenum < 1 || movenum > (active1.getMoves()).size()){
                    movenum = readInt("Invalid input. Chose your pokemon's move(1-4): ");
                }
            
                Move firstmove = active1.getMove(movenum - 1);
                System.out.println(active1.getName() + " used " + firstmove.getName());
            
                active1.attack(active2,firstmove.getName());
                System.out.println(active2.getName() + " now has " + active2.getHealth() + " HP");
            }
            else if(choice == 2){
                hI1.displayItems();
                int numchoice = readInt("Choose an item number: ");
                String option = hI1.getItem(numchoice - 1);
                
                
                while(!hI1.hasItem(option)){
                    option = readLine("Invalid input. Choose another item: ");
                }
                
                int healthBoost = hI1.useItem(option);
                active1.heal(healthBoost);
                System.out.println(active1.getName() + " healed by " + healthBoost);
                System.out.println(active1.getName() + " now has " + active1.getHealth() + " health");
            }
            
            if(active2.hasFainted()){
                System.out.println(active2.getName() + " has fainted!");
                
                boolean haspokemon = false;
                
                for(Pokemon p : pt2.getPokemons()){
                    if(!p.hasFainted()){
                        active2 = p;
                        System.out.println(pt2Name + "'s next pokemon is " + active2.getName());
                        haspokemon = true;
                        break;
                    }
                }
                if(!haspokemon){
                    System.out.println(pt1Name + " wins the battle!");
                    break;
                }
                
            }
            
            System.out.println(pt2Name + "'s turn!");
            System.out.println("1. Attack");
            System.out.println("2. Heal Pokemon");
            int choice2 = readInt("Chose an action: ");
            
            if(choice2 == 1){
                System.out.println(active2.getMoves());
                int move2num = readInt("Chose your pokemon's move(1-4): ");
            
                while(move2num < 1 || move2num > (active2.getMoves()).size()){
                    move2num = readInt("Invalid input. Chose your pokemon's move(1-4): ");
                }
            
                Move firstMove = active2.getMove(move2num - 1);
                System.out.println(active2.getName() + " used " + firstMove.getName());
            
                active2.attack(active1,firstMove.getName());
                System.out.println(active1.getName() + " now has " + active1.getHealth() + " HP");
            }
            else if(choice2 == 2){
                hI2.displayItems();
                int numchoice2 = readInt("Choose an item: ");
                String option2 = hI2.getItem(numchoice2 - 1);
                
                while(!hI2.hasItem(option2)){
                    option2 = readLine("Invalid input. Choose another item: ");
                }
                
                int health2Boost = hI2.useItem(option2);
                active2.heal(health2Boost);
                System.out.println(active2.getName() + " healed by " + health2Boost);
                System.out.println(active2.getName() + " now has " + active2.getHealth() + " health");
            }
            
            if(active1.hasFainted()){
                System.out.println(active1.getName() + " has fainted!");
                
                boolean hasPokemon = false;
                
                for(Pokemon p : pt1.getPokemons()){
                    if(!p.hasFainted()){
                        active1 = p;
                        System.out.println(pt1Name + "'s next pokemon is " + active1.getName());
                        hasPokemon = true;
                        break;
                    }
                }
                if(!hasPokemon){
                    System.out.println(pt2Name + " wins the battle!");
                    break;
                }
                
            }
        }
    }
}