class Game {

    private char[][] map = {
            "##########".toCharArray(),
            "|........|".toCharArray(),
            "|.######.|".toCharArray(),
            "|........|".toCharArray(),
            "##########".toCharArray()
    };
    private Pacman pacman = new Pacman(1, 1);
    private Ghost ghost = new Ghost(3, 8);
    public void render() {
        char[][] temp = copyMap();
        temp[pacman.getX()][pacman.getY()] =pacman.getSymbol();
        temp[ghost.getX()][ghost.getY()] =ghost.getSymbol();
        for (char[] row : temp) {
            System.out.println(row);
        }
    }
    public boolean update(char input) {
        pacman.move(map, input);
        ghost.move(map);
        return pacman.getX() == ghost.getX() &&
                pacman.getY() ==ghost.getY();
    }

    private char[][] copyMap() {
        char[][] copy =new char[map.length][];
        for (int i =0; i<map.length; i++) {
            copy[i] =map[i].clone();
        }
        return copy;
    }
}

 //public boolean update(char input) {
//        pacman.move(map, input);
//        ghost.move(map);
//        return pacman.getX() == ghost.getX() &&
//                pacman.getY() ==ghost.getY();
//    }