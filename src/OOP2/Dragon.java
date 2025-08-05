package OOP2;/*
Author: Azarya Silaen
 */

import java.util.Objects;

public class Dragon {

    private int level;
    private String attack;

    public Dragon(int level, String attack) {
        this.level = level;
        this.attack = attack;
    }

    public int getLevel() {
        return level;
    }

    public String getAttack() {
        return attack;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dragon)) return false;
        Dragon dragon = (Dragon) o;
        return level == dragon.level && Objects.equals(attack, dragon.attack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, attack);
    }

    public String fight() {
        String fight = "122";
        for (int i = 1; i <= level; i++) {
            fight += attack;
        }
        return fight;
    }
}
