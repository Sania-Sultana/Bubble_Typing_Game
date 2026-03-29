import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.util.Random;
public class Bubble
{
Random random;
    int positionX;
    int positionY;
    int velocityY;
    int acceleration;
    String answerText;
    String displayText;
    Color bubbleColor;
    private static final Color[] COLORS = {
        new Color(255, 255, 255, 153),
        new Color(255, 192, 203, 153),
        new Color(255, 255, 0, 77),
    };
Bubble()
    {
        random = new Random();
        positionX = random.nextInt(900 - Config.BUBBLE_RADIUS * 2) + Config.BUBBLE_RADIUS;
        positionY = random.nextInt(300) - 300;
        velocityY = 3;
        acceleration = 1;
        generateText();
        assignRandomColor();
    }
    public void generateText()
    {
        answerText = "A";
        displayText = answerText;
    }
    public void assignRandomColor()
    {
        bubbleColor = COLORS[random.nextInt(COLORS.length)];
    }

    public void draw(Graphics g)
    {
        g.setColor(bubbleColor);
        g.fillOval(positionX - Config.BUBBLE_RADIUS, positionY - Config.BUBBLE_RADIUS, Config.BUBBLE_RADIUS * 2,
        Config.BUBBLE_RADIUS * 2);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Monospace", Font.BOLD, 20));
        int width = g.getFontMetrics().stringWidth(displayText);
        int height = g.getFontMetrics().getHeight();
        g.drawString(displayText, positionX - width / 2, positionY + height / 2 - 2);
    }
    public void update()
    {
        positionY += velocityY;
    }
    public boolean checkCollision()
    {
        if (positionY > Config.GAME_HEIGHT - Config.BUBBLE_RADIUS) {
            positionY = -100;
            positionX = random.nextInt(900 - Config.BUBBLE_RADIUS * 2) + Config.BUBBLE_RADIUS;
            velocityY += acceleration;
            generateText();
            assignRandomColor();
            return true;
        }
        return false;
    }
    public boolean checkAnswer(String answer)
    {
        return answer.equals(answerText);
    }
    public void hideBubble()
    {
        positionY = -100;
        positionX = random.nextInt(900 - Config.BUBBLE_RADIUS * 2) + Config.BUBBLE_RADIUS;
        velocityY += acceleration;
        generateText();
        assignRandomColor();
    }
}  