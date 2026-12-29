public class Sudoku {
    Cell[][] board= new Cell[9][9];

    public Sudoku(int[][] s){
        tokenizer(s);
    }

    public Sudoku(){ //generates a board
        int[][] gen = new int[9][9];
        int i = 1;
        while(i<=17){
            int k = (int)(Math.random()*9);
            int p = (int)(Math.random()*9);
            int l = (int)(Math.random()*9)+1;
           
            //isViable method needed
            if(gen[k][p]==0 && isViable(gen, k, p, l)){
            gen[k][p]=l;
            i++;
            }
        }
        tokenizer(gen);
    }

    private boolean isViable(int[][] b, int k, int p, int l){
        for(int i = 0; i <9; i++){
             for(int j = 0; j<9; j++){
                 for (int h = topBox(k); h < 3+topBox(k); h++) {
                     for(int m=topBox(p); m<3+topBox(p);m++){
                         if(b[k][i]==l || b[j][p]==l || b[h][m]==l){
                         return false;
                 }
             }
         }
     }
        }
         return true;
     }


    private void tokenizer(int[][] s){ //makes the board comprise of cells instead of ints 
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                if(s[i][j]==0){ //if null
                    board[i][j] = new UnsolvedCell();
                }else{
                    board[i][j]= new SolvedCell(s[i][j]);
                }
            }
        }
    }


    public void autocandidate(){ //add the viable candidates to each cell
        for (int i = 0; i < 81; i++) { //iterates through the whole board and resets all of the candidates
            if(getCell(i) instanceof UnsolvedCell){
                ((UnsolvedCell)getCell(i)).reset();
            }
            if(getCell(i) instanceof WorkingCell){
                ((WorkingCell)getCell(i)).reset();
            }
        }

        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){//iterates through board
                if(board[i][j] instanceof SolvedCell || board[i][j] instanceof WorkingCell){
                    //when it finds a solved cell or working cell, it goes through its column, row, and box and removeifs the val
                    int v=0;
                    if (board[i][j] instanceof SolvedCell) {
                        v = ((SolvedCell)board[i][j]).getVal();
                    }else{
                         v = ((WorkingCell)board[i][j]).getVal();
                    }
                    for (int i2 = 0; i2 < 9; i2++) {
                        if(board[i2][j] instanceof UnsolvedCell){
                            ((UnsolvedCell)board[i2][j]).removeif(v);
                        }
                        if(board[i2][j] instanceof WorkingCell && i2!=i){
                            ((WorkingCell)board[i2][j]).removeif(v);
                        }
                    }
                    for (int j2 = 0; j2 < 9; j2++) {
                        if(board[i][j2] instanceof UnsolvedCell){
                            ((UnsolvedCell)board[i][j2]).removeif(v);
                        }
                        if(board[i][j2] instanceof WorkingCell && j2!=j){
                            ((WorkingCell)board[i][j2]).removeif(v);
                        }
                    }
                    //we are going to iterate through the little squares
                    for (int i3 = topBox(i); i3 < 3+topBox(i); i3++) {
                        for(int j3=topBox(j); j3<3+topBox(j);j3++){
                            if(board[i3][j3] instanceof UnsolvedCell){
                                ((UnsolvedCell)board[i3][j3]).removeif(v);
                            }
                            if(board[i3][j3] instanceof WorkingCell && i3!=i && j3!=j){
                                ((WorkingCell)board[i3][j3]).removeif(v);
                            }
                        }
                    }
                }
            }
                
            }
        }
    
        

    public void solve(){ //Trial and error through candidates until one of them works
        int i = 0;
        int direction = 1;
        autocandidate();

        boolean shouldAuto = true;
        while(i<81){
            shouldAuto=true;
            if(i<0){
                throw new IndexOutOfBoundsException("This sudoku is unsolvable!");
            }
            if(getCell(i) instanceof UnsolvedCell){
                if(getCell(i).candidates.size()>0){
                    setCell(i, new WorkingCell(getCell(i).getCandidates()));
                    direction=1;
                    shouldAuto=true;
                    i++;
                }else{
                    i--;
                    direction=-1;
                    shouldAuto=false;
                }
            }else if(getCell(i) instanceof SolvedCell){
                i+=direction;
                shouldAuto=false;
            }else {//it is a working cell
                if(!((WorkingCell) getCell(i)).canIncrementVal()){
                    setCell(i,new UnsolvedCell());
                    i--;
                    direction=-1;
                    shouldAuto=true;
                }else{
                    i++;
                    direction=1;
                    shouldAuto=true;

                }
            }
            if(shouldAuto){
                autocandidate();
            }
        }
        solveCells();
    }
                

    public boolean finished(){//returns if the board is finished
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                if(board[i][j] instanceof UnsolvedCell){
                    return false;
                }
            }
        }
        return true;
    }

    private void solveCells(){//any working cells turns into a solved cell DONE
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++){
                if(board[i][j] instanceof WorkingCell){
                    int val=((WorkingCell)board[i][j]).getVal();
                    board[i][j]= new SolvedCell(val);
                }
            }
        }
    }

    private int topBox(int i){
        switch (i) {
            case 0,1,2:
                return 0;
            case 3,4,5:
                return 3;              
        }
        return 6;

                
    }

    private Cell getCell(int i){
        return board[i/9][i%9];
    }

    private void setCell(int i, Cell c){
        board[i/9][i%9]=c;
    }

    public void print(){
            for ( int i = 0; i < 9; i++) {
                System.out.println("");
                for (int j = 0; j < 9; j++) {
                    if(board[i][j]instanceof SolvedCell){
                        System.out.print(((SolvedCell)board[i][j]).getVal()+"");
                    }else{
                        System.out.print(" ");
                    }
                    if(j!=8){
                        System.out.print("|");
                    }
                }
            }
            System.out.println();
        }
        
        
}
