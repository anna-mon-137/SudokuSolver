import java.security.InvalidParameterException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's play Sudoku! Would you like to generate a new board or solve an existing one?");
        System.out.println("Type g for generate and s for solve");
        Scanner input = new Scanner(System.in);
        String action =input.nextLine();
        while(!action.equals("g") && !action.equals("s")){
            System.out.println("Silly goose, " + action + " isn't s or g. Give it another try.");
            System.out.println("Type g for generate and s for solve");
            action =input.nextLine();
        }
        
        if(action.equals("g")){//generate a board
            Sudoku s = new Sudoku();
            System.out.println("Here is your board:");
            s.print();
            System.out.println("If you would like me to solve the board, type s.");
            action = input.nextLine();
            action.strip();
            action.toLowerCase();
            if(action.equals("s")){
                s.solve();
                System.out.println("Here is your finished board:");
                s.print();
            }
        }else if(action.equals("s")){
            int[][] board = new int[9][9];
            inputBoard(board,input);
            Sudoku s = new Sudoku(board);
            System.out.println("Here is the board you entered:");
            s.print();
            try {
                s.solve();
            } catch (IndexOutOfBoundsException e) {
                System.out.println("You entered in a unsolvable board! Tsk tsk.");
                input.close();
                System.exit(0);
            }
            System.out.println("Here is the solved board: ");
            s.print();
        }
        System.out.println("Thanks for playing!");
        input.close();

    
}
private static int getDigit(char c){
    int i = c-'0';
    if(i>9||i<0){
        throw new InvalidParameterException();
    }
    return i;
}

private static void inputBoard(int[][] board, Scanner input){
    System.out.println("Please input your board line by line, use zeroes for any unsolved cell:");

            for (int i = 0; i < 9; i++) {
                String in = "xyzlala";
                boolean done = false;
                while (!done) {
                    if(!in.equals("xyzlala")){
                        System.out.println("Silly goose, " + in +" is not a list of 9 integers. Please try again.");
                    }
                    System.out.println("Enter line #" + (i+1)+ ": ");
                    in =input.nextLine();
                    in.strip();
                    try {
                        char[] chars = in.toCharArray();
                        int[] ints = new int[9];
                        if(chars.length!=9){
                            throw new Exception();
                        }
                        for (int j = 0; j < 9; j++) {
                            ints[j]=getDigit(chars[j]);
                        }
                        board[i]=ints;
                        done=true;
                    } catch (Exception e) {
                    }  
                }
            }
}
}
