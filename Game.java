import java.util.Scanner;
class Player{
    private String player_name;
    
    public Player() {
        this.player_name = "";
}

    public void setPlayerName( String player_name){
        this.player_name = player_name;
    }

    public String getPlayerName(){
        return player_name;
    }
}

class Job{
    private String job_name;
    private int health;
    private int damage;
    private int speed;


    public Job(){
        this.job_name = "";
        this.health = 0;
        this.damage = 0;
        this.speed = 0;

    }

    public void setJobName( String job_name){
        this.job_name = job_name;
    }

    public void setJobHealth( int health){
        this.health = health;
    }
    public void setJobDamage( int damage){
        this.damage = damage;
    }
    public void setJobSpeed( int speed){
        this.speed = speed;
    }

    public String getJobName(){
        return job_name;
    }

    public int getJobHealth(){
        return health;
    }

    public int getJobDamage(){
        return damage;

    }

    public int getJobSpeed(){
        return speed;
    }
}

class Enemy{
    private String Enemy_name;
    private int enemy_health;
    private int enemy_damage;
    private int enemy_speed;

     public Enemy(String Enemy_name, int enemy_health, int enemy_damaage, int enemy_speed){
        this.Enemy_name = "";
        this.enemy_health = 0;
        this.enemy_damage = 0;
        this.enemy_speed = 0;

    }
    public void setEnemyName( String Enemy_name){
        this.Enemy_name = Enemy_name;
    }

    public void setEnemyHealth( int enemy_health){
        this.enemy_health = enemy_health;
    }
    public void setEnemyDamage( int enemy_damage){
        this.enemy_damage = enemy_damage;
    }
    public void setEnemySpeed( int enemy_speed){
        this.enemy_speed = enemy_speed;
    }

    public String getEnemy_name(){
        return Enemy_name;
    }

    public int getEnemyHealth(){
        return enemy_health;
    }

    public int getEnemyDamage(){
        return enemy_damage;
    }

    public int getEnemySpeed(){
        return enemy_speed;
    }
}


    
public class Game {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Player player = new Player();
        Job job = new Job();

        System.out.println("What is your name? : ");      
        player.setPlayerName(sc.nextLine());

        System.out.println("Pick a job");
        System.out.println();
        System.out.println("(|1| ARCHER, |2| WARRIOR, |3| MAGE, |4| ASSASSIN )");

        System.out.print("CHOICE: ");int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("You picked Archer ");
            job.setJobName("Archer");
            job.setJobDamage(10);
            job.setJobHealth(90);
            job.setJobSpeed(10);
        } else if (choice == 2) {
            System.out.println("You picked Warrior ");
            job.setJobName("Warrior");
            job.setJobHealth(120);
            job.setJobDamage(100);
            job.setJobSpeed(6);
        } else if (choice == 3) {
            System.out.println("You picked Mage ");
            job.setJobName("Mage");
            job.setJobHealth(60);
            job.setJobDamage(120);
            job.setJobSpeed(7);
        } else if (choice == 4){
            System.out.println(" You picked Assassin ");
            job.setJobName("Assassin");
            job.setJobHealth(90);
            job.setJobDamage(75);
            job.setJobSpeed(15);
        } else {
            System.out.println("PLEASE PICK ONE: ");
            
        } while (choice < 1 || choice > 4);

        System.out.println("These are your stats: "  );
        System.out.println("Player Name: " + player.getPlayerName());
        System.out.println("Job: " + job.getJobName());
        System.out.println("Health: "+ job.getJobHealth());
        System.out.println("Damage: " + job.getJobDamage());
        System.out.println("Speed: " + job.getJobSpeed());
        System.out.println();
        System.out.println("Beginning your journey...  ");

        System.out.println("You encounter a wild goblin ");

        Enemy[] enemies = {
        new Enemy("Slime", 50, 10, 5),
        new Enemy(),
        new Enemy(),
        new Enemy(),
        new Enemy()
        };
    }
}
