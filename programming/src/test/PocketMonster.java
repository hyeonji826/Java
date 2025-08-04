//package test;
//
//import java.util.Random;
//import java.util.Scanner;
//
//abstract class Animal {
//    String name;
//    int hp, maxHp, power,maxSkillCount,skillCount;
//
//    public Animal(String name, int hp, int maxHp, int power, int maxSkillCount) {
//        this.name = name;
//        this.hp = hp;
//        this.maxHp = maxHp;
//        this.power = power;
//        this.maxSkillCount = maxSkillCount;
//        this.skillCount = maxSkillCount;
//    }
//
//    abstract void attack();
//    abstract int getAttackPower();
//    abstract String getSkillName();
//    abstract void useSkill(Animal enemy);
//
//    boolean isAlive() {
//        return hp > 0;
//    }
//
//    boolean canUseSkill() {
//        return skillCount > 0;
//    }
//
//    void takeDamage(int damage) {
//        hp -= damage;
//        if (hp <= 0) hp=0;
//    }
//
//    void printStatus(){
//        System.out.println(name+"체력: "+hp + "/" +maxHp+"| 스킬 남은 횟수:"+skillCount);
//    }
//}
//
//class Psyduck extends Animal {
//    public Psyduck(){
//        super("피카츄",50,150,48,3);
//
//    }
//    @Override
//    void attack() {
//        System.out.println();
//    }
//
//    @Override
//    int getAttackPower() {
//        return power + new Random().nextInt(20);
//    }
//
//    @Override
//    String getSkillName() {
//        return "변신";
//    }
//
//    @Override
//    void skillDamage(Animal enemy) {
//
//    }
//}
//
//class Ditto extends Animal {
//    public Ditto(String name, int hp, int maxHp, int power,int maxSkillCount, int skillCount) {
//        this.name = "메타몽";
//        this.hp = 148;
//        this.maxHp = 180;
//        this.power = 48;
//        this.maxSkillCount = 3;
//        this.skillCount = 3;
//
//
//    }
//    @Override
//    void attack() {
//        System.out.println("공격력");
//    }
//
//    @Override
//    void getAttackPower() {
//
//    }
//
//    @Override
//    void getSkillName() {
//
//    }
//
//    @Override
//    void skillDamage() {
//
//    }
//}
//class Pickachu extends Animal {
//    public Pickachu(String name, int hp, int maxHp, int power,int maxSkillCount, int skillCount) {
//        this.name = "피카츄";
//        this.hp = 130;
//        this.maxHp = 180;
//        this.power = 53;
//        this.maxSkillCount = 3;
//        this.skillCount = 3;
//
//
//    }
//    @Override
//    void attack() {
//        System.out.println("공격력");
//    }
//
//    @Override
//    void getAttackPower() {
//
//    }
//
//    @Override
//    void getSkillName() {
//
//    }
//
//    @Override
//    void skillDamage() {
//
//    }
//}
//
//public class PocketMonster {
//}
