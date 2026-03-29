
import java.util.Random;
public class BubbleMath extends Bubble
{
    public void generateText()
    {
        generateBasicCalculation();
    }
    public void generateBasicCalculation()
    {
        Random random = new Random();
        int num1 = 0, num2 = 0, answer = 0;
        String operator = "";
        int operatorChoice = random.nextInt(4);
        if (operatorChoice == 0)
        {
            operator = "+";
            do
            {
                num1 = random.nextInt(10);
                num2 = random.nextInt(10);
                answer = num1 + num2;
            }
            while (answer >= 10);
        }
         else if (operatorChoice == 1)
          {
            operator = "-";
            do
            {
                num1 = random.nextInt(10);
                num2 = random.nextInt(10);
                if (num1 < num2)
                {
                    int temp = num1;
                    num1 = num2;
                    num2 = temp;
                }
                answer = num1 - num2;
            }
             while (answer < 0);
        }
         else if (operatorChoice == 2)
          {
            operator = "*";
            do
            {
                num1 = random.nextInt(10);
                num2 = random.nextInt(10);
                answer = num1 * num2;
            }
            while (answer >= 10);
        }
         else if (operatorChoice == 3)
          {
            operator = "/";
            do
            {
                num2 = random.nextInt(9) + 1;
                num1 = num2 * random.nextInt(10);
                answer = num1 / num2;
            }
             while (answer >= 10);
        }

        displayText = num1 + " " + operator + " " + num2;
        answerText = String.valueOf(answer);
    }
}

