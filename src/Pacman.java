 class Pacman extends GameEntity {

        public Pacman(int x, int y) {
            super(x, y, 'P');
        }
        public void move(char[][] map, char direction) {
            int newX = x;
            int newY = y;
            switch (direction) {
                case 'w': newX--;
                break;
                case 's': newX++;
                break;
                case 'a': newY--;
                break;
                case 'd': newY++;
                break;
            }
            if (map[newX][newY] != '#') {
                x = newX;
                y = newY;
            }
        }
        @Override
        public void move(char[][] map) {
        }
    }

