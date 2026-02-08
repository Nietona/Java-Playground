import java.util.Arrays;

public class palindrome
{
    public static void main(String[] args)
    {
        String inputString = "Bob";
        inputString = inputString.toLowerCase();
        boolean palindrome = true;
        int backwardsCount = inputString.length();
        double oddChecker = backwardsCount / 2;

        if (oddChecker % 1 == 0)
        {
            for (int forwardsCount = 0; forwardsCount < oddChecker; forwardsCount++)
            {
                char c = inputString.charAt(forwardsCount);
                char d = inputString.charAt(backwardsCount - 1);
                if (c != d)
                {
                    palindrome = false;
                    break;
                }
                backwardsCount = backwardsCount - 1;
            }
        }
        else
        {
            for (int forwardsCount = 0; forwardsCount < inputString.length(); forwardsCount++)
            {
                char c = inputString.charAt(forwardsCount);
                char d = inputString.charAt(backwardsCount - 1);
                if (c != d)
                {
                    palindrome = false;
                    break;
                }
                backwardsCount = backwardsCount - 1;
            }
        }
        if (palindrome == true)
        {
            System.out.println("Name is palindromic.");
        }
        else
        {
            System.out.println("Name is not palindromic.");
        }
    }
}