import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class ChromeDinosaur extends JPanel implements ActionListener, KeyListener{

    int boardWidth = 750;
    int boardHeight = 250;

    Image dinosaurImg;
    Image dinosaurDeadImg;
    Image dinosaurJumpImg;
    Image cactus1Img;
    Image cactus2Img;
    Image cactus3Img;

    class Block {
        int x;
        int y;
        int width;
        int height;
        Image img;

        Block(int x, int y, int width, int height, Image img) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.img = img;
        }
    }

    int dinosaurWidth = 88;
    int dinosaurHeight = 94;
    int dinosaurX = 50;
    int dinosaurY = boardHeight - dinosaurHeight;

    Block dinosaur;

    //cactus
    int cactus1Width =34;
    int cactus2Width =69;
    int cactus3Width =102;

    int cactusHeight =70;
    int cactusX=700;
    int cactusY= boardHeight-cactusHeight;
    ArrayList<Block> cactusArray;

    //physics
    int velocityX=-12;
    int velocityY=0;//dinosaur jump speed
    int gravity=1;

    Timer gameLoop;
    Timer placeCactusTimer;

    public ChromeDinosaur() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.lightGray);
        setFocusable(true);
        addKeyListener(this);

        dinosaurImg = new ImageIcon(getClass().getResource("/img/dino-run.gif")).getImage();
        dinosaurDeadImg = new ImageIcon(getClass().getResource("/img/dino-dead.png")).getImage();
        dinosaurJumpImg = new ImageIcon(getClass().getResource("/img/dino-jump.png")).getImage();
        cactus1Img = new ImageIcon(getClass().getResource("/img/cactus1.png")).getImage();
        cactus2Img = new ImageIcon(getClass().getResource("/img/cactus2.png")).getImage();
        cactus3Img = new ImageIcon(getClass().getResource("/img/cactus3.png")).getImage();

        //dinosaur
        dinosaur = new Block(dinosaurX, dinosaurY, dinosaurWidth, dinosaurHeight, dinosaurImg);
        //cactus
        cactusArray =new ArrayList<Block>();

        //gameloop Timer
        gameLoop =new Timer(1000/60, this); //this-Chromedinosaur class, 10000/60= 60 frames per 1000ms
        gameLoop.start();
        //place cactus Timer
        placeCactusTimer =new Timer(1500,new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e){
                placeCactus();
            }
        });
        placeCactusTimer.start();

    }

    void placeCactus(){
        double placeCactusChance =Math.random();//0-0.999
        if(placeCactusChance>0.90){//10%
            Block cactus= new Block(cactusX, cactusY, cactus3Width, cactusHeight, cactus3Img);
            cactusArray.add(cactus);
        }
        else if(placeCactusChance>0.70){//20%
            Block cactus= new Block(cactusX, cactusY, cactus2Width, cactusHeight, cactus2Img);
            cactusArray.add(cactus);
        }
        else if(placeCactusChance>0.50){//20%
            Block cactus= new Block(cactusX, cactusY, cactus1Width, cactusHeight, cactus1Img);
            cactusArray.add(cactus);
        }

    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        //dinosaur
        g.drawImage(dinosaur.img, dinosaur.x, dinosaur.y, dinosaur.width, dinosaur.height, this);
        //cactus
        for(int i=0;i<cactusArray.size();i++){
            Block cactus = cactusArray.get(i);
            g.drawImage(cactus.img, cactus.x, cactus.y, cactus.width, cactus.height,null);
        }
    }

    public void move(){
        //dinosaur
        velocityY+= gravity;
        dinosaur.y+= velocityY;

        if(dinosaur.y > dinosaurY){
            dinosaur.y=dinosaurY;
            velocityY =0;
            dinosaur.img= dinosaurImg;
        }
        //cactus
        for(int i=0;i<cactusArray.size();i++){
            Block cactus= cactusArray.get(i);
            cactus.x +=velocityX;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
      repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()== KeyEvent.VK_SPACE) {
            if(dinosaur.y==dinosaurY){
                velocityY= -17;
                dinosaur.img= dinosaurJumpImg;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
