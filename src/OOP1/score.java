package OOP1;

/*
Author: Azarya Silaen
 */public class score {
    public static void main(String[] args) {
        int point = 100;
        System.out.println("Score = " + point);
        int count = 0;
        System.out.println("Number of deductions = " + count);

        for (int i = 0; i <4; i++) {
            System.out.println("5 points are deducted from the score...");
            count++;
            point -= 5;
        }

        System.out.println("Number of deductions made: " + count);
        System.out.println("Final score: " + point);
    }
}
