package Lakers;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class Lakers extends JFrame implements KeyListener, ActionListener {

    // Player
    private int p = 45, p1 = 45;
    private final int playerSize = 30;
    private final int playerSpeed = 10;
    private final Image playerImage;
    private Image enemyImage;

    // Enemy
    private int ex, ey;
    private final int enemySize = 30;
    private final int enemySpeed = 5;

    private boolean l, r, u, d;
    private boolean won = false;
    private boolean gameOver = false;

    private int level = 1;
    private int score = 0; // New: Score variable

    private final int TILE = 40;
    private final List<Rectangle> mazeWalls = new ArrayList<>();
    private final List<Rectangle> coins = new ArrayList<>(); // New: Coin list
    private final int MAX_COINS_PER_LEVEL = 15; // New: Max coins

    // Finish lines
    private final Rectangle finishLevel1 =
            new Rectangle(4 * TILE, 11 * TILE, TILE, TILE);

    private final Rectangle finishLevel2 =
            new Rectangle(18 * TILE, 15 * TILE, TILE, TILE);

    private final int rows = 17;
    private final int cols = 34;
    private int[][] maze;
    private final int[][] mazeLevel1 = {
    {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
    {1,0,0,0,1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
    {1,0,1,0,1,0,1,1,1,0,1,0,1,1,1,1,1,1,0,1,0,1,1,1,1,0,1,1,1,0,1,0,1,1},
    {1,0,1,0,0,0,0,0,1,0,0,0,1,0,0,0,0,1,0,0,0,0,0,0,1,0,0,0,1,0,1,0,0,1},
    {1,1,1,1,1,1,1,0,1,1,1,0,1,1,0,1,0,1,0,1,0,1,0,0,1,0,1,1,1,0,1,0,0,1},
    {1,0,0,0,0,0,1,0,0,0,1,0,0,0,0,1,0,1,0,1,0,1,1,0,1,0,1,0,0,0,1,1,0,1},
    {1,1,1,1,1,0,1,1,1,0,1,1,1,0,0,0,0,0,0,1,0,0,1,0,1,0,1,1,0,1,1,0,0,1},
    {1,0,1,0,1,0,0,0,0,0,0,0,1,1,0,1,0,1,0,0,0,0,1,0,0,0,0,0,0,1,0,0,0,1},
    {1,0,1,0,1,1,0,1,1,0,1,0,1,0,0,1,0,0,0,1,0,0,1,0,1,1,0,1,0,1,0,1,0,1},
    {1,0,0,0,0,0,0,0,1,0,1,0,1,0,1,1,0,1,0,1,1,0,1,1,1,0,0,1,0,1,0,1,0,1},
    {1,1,0,1,1,1,1,1,1,0,1,1,1,0,0,1,1,1,0,0,0,0,0,0,0,0,1,1,0,0,0,1,0,1},
    {1,0,0,1,0,0,0,0,1,0,0,0,0,0,0,0,0,1,1,1,0,1,1,0,1,1,1,0,0,1,0,1,0,1},
    {1,0,1,1,0,1,1,0,1,1,1,1,1,1,0,1,0,0,0,1,0,0,1,0,1,0,0,0,1,1,0,1,0,1},
    {1,0,0,1,0,0,1,0,0,0,0,0,1,0,0,1,0,1,0,1,0,0,1,0,1,0,1,1,1,0,0,1,0,1},
    {1,1,0,1,1,0,1,0,0,1,1,0,1,1,1,1,0,1,0,1,1,1,1,0,1,0,0,0,0,0,1,1,0,1},
    {1,0,0,0,0,0,1,0,0,1,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,1},
    {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
    };

    private final int[][] mazeLevel2 = {
    {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
    {1,0,0,0,1,0,1,0,0,0,1,0,0,0,0,0,1,0,0,0,1,0,0,0,1,0,0,0,1,0,0,0,0,1},
    {1,0,1,0,1,0,1,0,1,1,1,0,1,0,1,1,1,0,1,0,1,0,1,1,1,0,1,0,1,1,1,0,0,1},
    {1,0,1,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
    {1,1,1,1,1,0,1,1,1,0,1,1,1,1,0,1,0,1,1,1,0,1,1,0,1,1,0,1,1,0,1,1,1,1},
    {1,0,0,0,0,0,1,0,0,0,1,0,0,0,0,1,0,0,0,1,0,0,0,0,1,0,0,0,0,0,1,0,0,1},
    {1,0,1,0,1,1,1,1,1,1,1,1,1,1,0,1,1,1,0,1,0,0,0,0,0,1,1,1,0,1,1,0,1,1},
    {1,0,1,0,0,1,0,1,0,0,0,0,0,1,0,0,0,1,0,1,0,0,0,1,0,0,0,1,0,1,0,0,0,1},
    {1,0,1,0,0,0,0,1,0,1,1,1,0,1,0,1,0,1,0,1,0,0,0,1,0,1,1,1,0,0,0,0,0,1},
    {1,0,1,1,1,1,1,1,0,1,0,1,0,1,0,1,0,1,0,1,0,0,1,1,0,1,0,1,0,0,1,1,0,1},
    {1,0,0,0,1,0,0,0,0,0,0,1,0,1,0,1,0,1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,1},
    {1,0,1,0,1,1,0,1,1,0,1,1,1,1,0,1,0,1,0,1,1,0,0,1,0,1,1,0,1,1,0,1,0,1},
    {1,0,1,0,0,1,1,1,0,0,0,1,0,0,0,0,0,0,0,1,0,0,0,1,0,1,0,0,0,1,0,1,0,1},
    {1,0,1,0,0,1,0,1,0,1,0,1,0,1,0,1,0,1,1,1,0,1,0,1,0,1,0,0,1,1,0,0,0,1},
    {1,0,1,1,0,1,0,1,0,1,0,1,0,1,0,1,0,0,0,0,0,1,0,1,0,1,1,0,0,1,0,0,0,1},
    {1,0,0,0,0,0,0,0,0,1,0,0,0,1,0,0,0,0,0,0,0,1,0,1,0,0,0,0,0,1,0,1,0,1},
    {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
    };

    private final JPanel gamePanel;
    private final Timer gameLoop;

    public Lakers() {
        setTitle("Maze Game");
        setSize(mazeLevel1[0].length * TILE + 16, mazeLevel1.length * TILE + 39);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        playerImage = new ImageIcon(getClass().getResource("lala (1).png")).getImage();
        // **Note:** You must ensure "lala (1).png" and "enemy.png" (if you want an image for the enemy)
        // are in the same directory as the compiled class file, or adjust the path.
        // For simplicity, the enemy remains a red circle as per your original code.

        loadLevel();

        gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawMaze(g);
                drawFinish(g);
                drawCoins(g); // New: Draw coins
                drawEnemy(g);
                drawPlayer(g);
                drawScore(g); // New: Draw score

                if (gameOver) {
                    g.setColor(Color.RED);
                    g.setFont(new Font("Arial", Font.BOLD, 100));
                    g.drawString("GAME OVER", 370, 300);
                }
                if (won) {
                    g.setColor(Color.GREEN);
                    g.setFont(new Font("Arial", Font.BOLD, 100));
                    g.drawString("YOU WIN!", 370, 300);
                }
            }
        };
        gamePanel.setFocusable(true);
        gamePanel.addKeyListener(this);
        gamePanel.setBackground(Color.WHITE);
        gamePanel.setPreferredSize(
                new Dimension(mazeLevel1[0].length * TILE,
                        mazeLevel1.length * TILE)
        );

        add(gamePanel, BorderLayout.CENTER);
        JButton restartButton = new JButton("Restart");
        restartButton.setFocusable(false);
        restartButton.addActionListener(e -> restartGame());
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(restartButton);
        add(bottomPanel, BorderLayout.SOUTH);

        gameLoop = new Timer(16, this);
        gameLoop.start();
        setVisible(true);
    }
    class Node {
        int r, c;
        Node parent;
        Node(int r, int c, Node p) {
            this.r = r;
            this.c = c;
            this.parent = p;
        }
    }

    private void randomizePositions(int[][] maze) {
        List<Point> freeCells = new ArrayList<>();
        for (int r = 0; r < maze.length; r++) {
            for (int c = 0; c < maze[r].length; c++) {
                if (maze[r][c] == 0) {
                    freeCells.add(new Point(c, r));
                }
            }
        }

        if (freeCells.size() < 3) return;

        // Player Start
        Point playerStart = freeCells.remove((int)(Math.random() * freeCells.size()));
        p = playerStart.x * TILE + 5;
        p1 = playerStart.y * TILE + 5;

        // Enemy Start
        Point enemyStart = freeCells.remove((int)(Math.random() * freeCells.size()));
        ex = enemyStart.x * TILE;
        ey = enemyStart.y * TILE;

        // Finish Point
        Point finishPoint = freeCells.remove((int)(Math.random() * freeCells.size()));
        Rectangle finish = (level == 1) ? finishLevel1 : finishLevel2;
        finish.setLocation(finishPoint.x * TILE, finishPoint.y * TILE);

       
        coins.clear();
        int numCoins = Math.min(MAX_COINS_PER_LEVEL, freeCells.size());
        for (int i = 0; i < numCoins; i++) {
            Point coinPoint = freeCells.remove((int)(Math.random() * freeCells.size()));
          
            int coinSize = TILE / 1;
            int coinX = coinPoint.x * TILE + (TILE - coinSize) / 1;
            int coinY = coinPoint.y * TILE + (TILE - coinSize) / 1;
            coins.add(new Rectangle(coinX, coinY, coinSize, coinSize));
        }
    }

    private Point findNextStep() {
        int[][] maze = (level == 1) ? mazeLevel1 : mazeLevel2;

        int sr = ey / TILE;
        int sc = ex / TILE;
        int tr = p1 / TILE;
        int tc = p / TILE;

      
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        java.util.Queue<Node> q = new java.util.LinkedList<>();
        q.add(new Node(sr, sc, null));
        visited[sr][sc] = true;

        Node end = null;
        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };

        while (!q.isEmpty()) {
            Node cur = q.poll();
            if (cur.r == tr && cur.c == tc) {
                end = cur;
                break;
            }

            for (int i = 0; i < 4; i++) {
                int nr = cur.r + dr[i];
                int nc = cur.c + dc[i];

                if (nr >= 0 && nc >= 0 &&
                        nr < maze.length && nc < maze[0].length &&
                        maze[nr][nc] == 0 && !visited[nr][nc]) {

                    visited[nr][nc] = true;
                    q.add(new Node(nr, nc, cur));
                }
            }
        }

        if (end == null) return null;

        while (end.parent != null && end.parent.parent != null)
            end = end.parent;

        return new Point(end.c * TILE, end.r * TILE);
    }

    private void loadLevel() {
        mazeWalls.clear();
        int[][] currentMaze = (level == 1) ? mazeLevel1 : mazeLevel2;

        for (int r = 0; r < currentMaze.length; r++)
            for (int c = 0; c < currentMaze[r].length; c++)
                if (currentMaze[r][c] == 1)
                    mazeWalls.add(new Rectangle(c * TILE, r * TILE, TILE, TILE));
        randomizePositions(currentMaze);
    }

    

    private void drawPlayer(Graphics g) {
        g.drawImage(playerImage, p, p1, playerSize, playerSize, null);
    }

    private void drawEnemy(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ex, ey, enemySize, enemySize);
    }

    private void drawMaze(Graphics g) {
        g.setColor(Color.BLACK);
        mazeWalls.forEach((wall) -> {
            g.fillRect(wall.x, wall.y, wall.width, wall.height);
        });
    }

    private void drawFinish(Graphics g) {
        g.setColor(Color.BLUE); // Changed finish line color to differentiate from enemy
        Rectangle f = (level == 1) ? finishLevel1 : finishLevel2;
        g.fillRect(f.x, f.y, f.width, f.height);
    }

   
    private void drawCoins(Graphics g) {
        g.setColor(Color.YELLOW);
        coins.forEach((coin) -> {
            g.fillOval(coin.x, coin.y, coin.width, coin.height);
        });
    }

    // New: Draw Score
    private void drawScore(Graphics g) {
        g.setColor(Color.BLUE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 25);
        g.drawString("Level: " + level, 10, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!won && !gameOver) {
            movePlayer();
            moveEnemy();
            checkWinOrLose();
        }
        gamePanel.repaint();
    }

    private void movePlayer() {
        int nx = p, ny = p1;
        if (l) nx -= playerSpeed;
        if (r) nx += playerSpeed;
        if (u) ny -= playerSpeed;
        if (d) ny += playerSpeed;

        if (!collides(new Rectangle(nx, p1, playerSize, playerSize))) p = nx;
        if (!collides(new Rectangle(p, ny, playerSize, playerSize))) p1 = ny;
    }

    private void moveEnemy() {
        Point next;
        next = findNextStep();
        if (next == null) return;

        if (ex < next.x) ex = Math.min(ex + enemySpeed, next.x);
        if (ex > next.x) ex = Math.max(ex - enemySpeed, next.x);
        if (ey < next.y) ey = Math.min(ey + enemySpeed, next.y);
        if (ey > next.y) ey = Math.max(ey - enemySpeed, next.y);
    }

    private boolean collides(Rectangle r) {
        return mazeWalls.stream().anyMatch((wall) -> (r.intersects(wall)));
    }

    private void checkWinOrLose() {
        Rectangle player = new Rectangle(p, p1, playerSize, playerSize);
        Rectangle enemy = new Rectangle(ex, ey, enemySize, enemySize);
        Rectangle finish = (level == 1) ? finishLevel1 : finishLevel2;

     
        if (player.intersects(enemy)) {
            gameOver = true;
            gameLoop.stop();
            return;
        }

      
        Iterator<Rectangle> coinIterator = coins.iterator();
        while (coinIterator.hasNext()) {
            Rectangle coin = coinIterator.next();
            if (player.intersects(coin)) {
                coinIterator.remove(); 
                score += 10;         
            }
        }

       
        if (player.intersects(finish)) {
            if (level == 1) {
                level = 2;
                loadLevel();
            } else {
                won = true;
                gameLoop.stop();
            }
        }
    }
    private void restartGame() {
        level = 1;
        won = false;
        gameOver = false;
        score = 0; 

        l = r = u = d = false;

        loadLevel();

        if (!gameLoop.isRunning()) {
            gameLoop.start();
        }

        gamePanel.requestFocusInWindow();
    }

    @Override
    public void keyPressed(KeyEvent e) { setKey(e.getKeyCode(), true); }
    @Override
    public void keyReleased(KeyEvent e) { setKey(e.getKeyCode(), false); }
    @Override
    public void keyTyped(KeyEvent e) {}

    private void setKey(int key, boolean pressed) {
        if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) l = pressed;
        if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) r = pressed;
        if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) u = pressed;
        if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) d = pressed;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Lakers::new);
    }
}
