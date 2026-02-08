import java.util.Arrays;

public class Sevenboom
{
        public static void main(String[] args)
        {
                int[] inputArray = {1, 3, 5, 8};

                boolean included = false;

                String strArray = Arrays.toString(inputArray);

                for (int i = 0; i < strArray.length(); i++){
                char c = strArray.charAt(i);
                        if (c == 7)
                        {
                                included = true;
                                break;
                        }
                }
                if (included == true)
                {
                        System.out.println("BOOM!");
                }
                else
                {
                        System.out.println("There is no 7 in the array");
                }

        }
}