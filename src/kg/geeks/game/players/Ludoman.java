package kg.geeks.game.players;

import java.util.Random;

public class Ludoman extends Hero{
    Random rand = new Random();
    public Ludoman(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.TWO_DICE);

    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int dice1 = rand.nextInt(1,6);
        int dice2 = rand.nextInt(1,6);
        if (dice1 == dice2 && getHealth() >0) {
            int i = dice1 * dice2;
            System.out.println(this.getName() + ": Игральные кости совпали и " + this.getName() + " наносит " +
                    i + " урона к боссу");
            boss.setHealth(boss.getHealth() - i);
        }else  {
            int a = dice1 + dice2;
            Hero hero = heroes[rand.nextInt(heroes.length)];
            hero.setHealth(hero.getHealth() - a);
            System.out.println("У Ludaman не совпали игральные кости и наносит урон: " + a +" урона к " + hero.getName());
        }}
    }

