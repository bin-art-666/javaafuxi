package classtest;

public class son extends farther implements consumer {
    int sonMenoy;

    public son(int money, int sonMenoy) {
        super(money);
        this.sonMenoy = sonMenoy;
    }

    @Override
    public int getMoney() {
        return sonMenoy;
    }

    @Override
    public void consumell() {
        System.out.println("son consumell");
    }
}
