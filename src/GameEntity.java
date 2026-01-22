abstract class GameEntity {

    protected int x;
    protected int y;
    protected char symbol;
    public GameEntity(int x, int y, char symbol) {
        this.x = x;
        this.y = y;
        this.symbol = symbol;
    }
    public abstract void move(char[][] map);
    public int getX() { return x; }
    public int getY() { return y; }
    public char getSymbol() { return symbol; }
}