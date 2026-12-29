
import java.util.ArrayList;

public class WorkingCell extends Cell{ 
    //Working cells are for the solve method only, they hold both a temporary val and candidates, and can update the val if impossible.
    private int val;
    private int index=0;

    public WorkingCell(ArrayList<Integer> can){
        candidates=can;
        val=candidates.get(index);
    }

    public int getVal(){
        return val;
    }

    public boolean canIncrementVal(){
        //this method will update the val to the next possible one, and if we can't, then it returns false.
        index++;
        try {
            val=candidates.get(index);
            return true;
        } catch (Exception IndexOutOfBoundsException){
            return false;
        }
    }

    public void reset(){
        //resets the candidates so all of the candidates are possible. used to give a fresh start when autocandidating.
        candidates.clear();
        for (int i = 1; i < 10; i++) {
            candidates.add(i);
        }
    }

    public void removeif(int c){ //removes the candidate, but keeps it from throwing errors at us.
        if (candidates.contains(c)) {
            candidates.remove((Integer)c); //need to cast or else it tries to remove at  index c
        }
    }
}
