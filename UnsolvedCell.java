
public class UnsolvedCell extends Cell {
    public void removeif(int c){ //remove but makes sure there are no errors thrown at us
        if (candidates.contains(c)) {
            candidates.remove((Integer)c); //need to cast or else it tries to remove at  index c
        }
    }

    public void reset(){
        //resets the candidates so all of the candidates are possible. used to give a fresh start when autocandidating.
        candidates.clear();
        for (int i = 1; i < 10; i++) {
            candidates.add(i);
        }
    }

}
