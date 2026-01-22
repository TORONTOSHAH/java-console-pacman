 import java.util.Random;

    class Ghost extends GameEntity {
        private Random random = new Random();
        public Ghost(int x, int y) {
            super(x, y, 'G');
        }
        @Override
        public void move(char[][] map) {
            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};
            int dir = random.nextInt(4);
            int newX = x + dx[dir];
            int newY = y + dy[dir];
            if (map[newX][newY] != '#') {
                x = newX;
                y = newY;
            }
        }
}
