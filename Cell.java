import java.util.ArrayList;
import java.util.List;

public abstract class Cell {
    public ArrayList<Integer> candidates = new ArrayList<Integer>(List.of(1,2,3,4,5,6,7,8,9)); //Starts out with all of the candidates.

    public ArrayList<Integer> getCandidates(){
        return candidates;
    }

}

