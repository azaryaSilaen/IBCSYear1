package OOP3;/*
Author: Azarya Silaen
 */

public class Formula {

    public static int randomInt (int min, int max) {
        return (int) (Math.random() * (max - min + 1) + min);
    }
    public static double randomDouble (double min, double max) {
        return (Math.random()*(max-min+1)+min);
    }

    public static void timer (int seconds) throws InterruptedException {
        //timer

        String backspace = "\b";
        int test;
        int count;

        for (int i = seconds; i >= 0; i--) {
            System.out.print(i);
            Thread.sleep(1000);
            test = i;
            count = 0;
            while (test > 0)  {
                test/=10;
                count++;
            }
            for (int j = count; j >= 0; j--) {
                System.out.print(backspace);
            }
        }
    }
    public static void timer (int minute, int seconds) throws InterruptedException {
        //timer
        String backspace = "\b";
        int test;
        int count;

        while (seconds > 60) {
            seconds-=60;
            minute++;
        }

        for (int i = minute; i >= 0; i--) {
            System.out.print(i + ":");
            for (int j = seconds; j>= 0; j--) {

                if (j >= 10) {
                    System.out.print(j);
                    Thread.sleep(1000);

                }
                else {
                    System.out.print("0"+j);
                    Thread.sleep(1000);
                }
                System.out.print("\b\b");
            }
            seconds = 59;
            test = i;
            count = 0;
            while (test > 0)  {
                test/=10;
                count++;
            }
            for (int j = count+3; j >= 0; j--) {
                System.out.print(backspace);
            }
        }
    }
    public static void timer (int hours, int minute, int seconds) throws InterruptedException {
        //timer
        String backspace = "\b";
        int test;
        int count;

        while (seconds > 60) {
            seconds-=60;
            minute++;
        }
        while (minute > 60) {
            minute-=60;
            hours++;
        }

        for (int i = hours; i >= 0; i--) {
            System.out.print(i + ":");
            for (int j = minute; j>= 0; j--) {
                if (j >= 10) {
                    System.out.print(j+":");
                }
                else {
                    System.out.print("0"+j+":");
                }
                for (int s = seconds; s >=0; s--) {
                    if (s >= 10) {
                        System.out.print(s);
                        Thread.sleep(1000);

                    }
                    else {
                        System.out.print("0"+s);
                        Thread.sleep(1000);
                    }
                    System.out.print("\b\b");
                }
                seconds = 60;
                System.out.print("\b\b\b");
            }
            minute = 59;
            test = i;
            count = 0;
            while (test > 0)  {
                test/=10;
                count++;
            }
            for (int j = count+6; j >= 0; j--) {
                System.out.print(backspace);
            }
        }
    }

    public static int JosephusProblem (int number) {
        int power = 0;
        while (Math.pow(2, power) < number) {
            power++;
        }

        return (int) ((number - (Math.pow(2, (power-1))))*2+1);
    }
    public int[] selectionSort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            int index = i;
            int smallest = nums[index];
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < smallest) {
                    index = j;
                    smallest = nums[j];
                }
            }
            if (index != i) {
                nums[index] = nums[i];
                nums[i] = smallest;
            }
        }
        return nums;
    }
    public static void bubbleSort(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 1; j < (nums.length - i); j++) {
                if (nums[j - 1] < nums[j]) {
                    int temp = nums[j - 1];
                    nums[j - 1] = nums[j];
                    nums[j] = temp;
                }
            }
        }
    }


    public static double areaTriangle (double base, double height) {
        return base*height/2;
    }
    public static double circumferenceTriangle (double a, double b, double c) {
        return a+b+c;
    }

    public static void print( String text, int n )
    {
        if ( n > 0 )
        {
            System.out.println(text);
            print(text , n-1);
        }
        // if n is 0 or less, do nothing
    }

    public static double areaRectangle (double length, double width) {
        return length*width;
    }
    public static double circumferenceRectangle (double length, double width) {
        return 2*(length+width);
    }

    public static double areaCircle (double radius) {
        return Math.PI*Math.pow(radius,2);
    }
    public static double circumferenceCircle (double radius) {
        return Math.PI*radius*2;
    }

    public static double distanceXYZ (double x1, double y1, double z1, double x2, double y2, double z2) {
        return Math.sqrt(Math.pow((x2-x1), 2) + Math.pow((y2-y1), 2) + Math.pow((z2-z1), 2));
    }
}
