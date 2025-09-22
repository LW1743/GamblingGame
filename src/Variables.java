public final class Variables {

    static Variables variables;

    public double money = 100;
    public int dice1 = 1, dice2 = 2, dice3 = 3, diceVariant = 0;

    public void setMoney(double money) {
        this.money = money;
    }

    public double getMoney() {
        return money;
    }

    public static Variables getInstance() {
        if(variables == null) {
            variables = new Variables();
        }
        return variables;
    }

    public void setDice(int dice1, int dice2, int dice3) {
        this.dice1 = dice1;
        this.dice2 = dice2;
        this.dice3 = dice3;
    }

    public int getDice1() {
        return dice1;
    }
    public int getDice2() {
        return dice2;
    }
    public int getDice3() {
        return dice3;
    }


}
