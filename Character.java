public class Character {

    String name;
    double life;

    Character(String name) {
        this.name = name;
        this.life = 100;
    }

    double GetLife() {
        return this.life;
    }

    void TakeDamage(double amount){
        this.life -= amount;
    }

}
