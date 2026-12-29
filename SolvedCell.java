public class SolvedCell extends Cell{
    private int val;

    public SolvedCell(int val){
        this.val=val;
        candidates.clear(); //Solved cells have no candidates, prob could have made that not a cell variable but whatever too late.
    }

    public int getVal(){
        return val;
    }
}