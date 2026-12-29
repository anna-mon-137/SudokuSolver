public class Test{
    public static void main(String[] args) {

        long startTime = System.nanoTime();
        int[][] s = {{5,3,0,0,7,0,0,0,0},
                    {6,0,0,1,9,5,0,0,0},
                    {0,9,8,0,0,0,0,6,0},
                    {8,0,0,0,6,0,0,0,3},
                    {4,0,0,8,0,3,0,0,1},
                    {7,0,0,0,2,0,0,0,6},
                    {0,6,0,0,0,0,2,8,0},
                    {0,0,0,4,1,9,0,0,5},
                    {0,0,0,0,8,0,0,7,9}};

        Sudoku hi = new Sudoku(s);
        hi.autocandidate();
        System.out.println("done 1");
        hi.solve();
        hi.print();

        

        int[][] lol = {{6,0,0,0,0,1,0,0,0},
                        {0,0,7,5,0,0,8,6,0},
                        {0,0,0,0,0,0,0,0,2},
                        {2,0,3,0,0,5,1,0,0},
                        {1,7,0,0,3,0,0,0,6},
                        {0,5,6,0,2,0,0,0,0},
                        {0,0,0,0,0,8,9,0,0},
                        {0,0,1,0,0,0,3,7,0},
                        {0,4,0,0,9,0,0,0,0}};
        Sudoku hello = new Sudoku(lol);
        hello.solve();
        System.out.println(hello.finished());
        hello.print();
        

        
        
        

        int[][] hehelol = {{0,6,8,2,3,0,0,4,0},
                        {0,4,0,0,5,0,6,3,9},
                        {3,9,5,0,4,0,0,0,8},
                        {5,0,0,1,0,7,0,2,3},
                        {1,7,0,0,0,3,0,8,0},
                        {9,0,3,0,0,0,0,5,1},
                        {8,0,9,0,0,2,3,0,0},
                        {0,0,2,9,7,0,8,0,0},
                        {0,0,0,0,0,6,5,0,0}};

        Sudoku hihi = new Sudoku(hehelol);
        hihi.solve();
        System.out.println(hihi.finished());
        hihi.print();

        long endTime = System.nanoTime();

        long executionTime
            = (endTime - startTime) / 1000000;
        
        System.out.println("Time = " + executionTime);
        //goal: get time under 1 sec

        int[][] lmao = new int[9][9];
        lmao[0][0]=3;
        lmao[0][4]=4;
        lmao[1][1]=1;
        lmao[2][0]=8;
        
        Sudoku hola = new Sudoku(lmao);
        hola.solve();
        hola.print();
        System.out.println();
        System.out.println(('a'-'0'));
    }
}