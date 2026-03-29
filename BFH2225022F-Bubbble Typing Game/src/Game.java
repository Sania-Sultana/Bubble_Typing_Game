
public class Game
{
    Game()
    {
        GameFrame frame = new GameFrame();
        frame.add(new WelcomeScreen());
        frame.pack();
        frame.setLocationRelativeTo(null);
    }
}
