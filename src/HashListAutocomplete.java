import java.util.List;
import java.util.*;

public class HashListAutocomplete implements Autocompletor {
    private static final int MAX_PREFIX = 10;
    private Map<String, List<Term>> myMap;
    private int mySize;

    public HashListAutocomplete(String[] terms, double[] weights) {
            if(terms == null || weights == null){
                throw new NullPointerException("One or more arguments null");
            }
            if(terms.length != weights.length){
                throw new IllegalArgumentException("terms and weights are not the same lenght");
            }
            initialize(terms,weights);
    }

    @Override
    public List<Term> topMatches(String prefix, int k) {
        String temp = prefix;
        if(prefix.length()>MAX_PREFIX){
            temp = prefix.substring(0,MAX_PREFIX);
        }
        if(!myMap.containsKey(temp)){
            return new ArrayList<>();
        }
        List<Term> all = myMap.get(temp);
        List<Term> list = all.subList(0, Math.min(k, all.size()));
        // TODO Auto-generated method stub
        return list;
    }

    @Override
    public void initialize(String[] terms, double[] weights) {
        // TODO Auto-generated method stub
        myMap = new HashMap<>();
        mySize = 0; 
        for(int i = 0; i < terms.length; i++){
            String term = terms[i];
            for(int j = 0; j < Math.min(MAX_PREFIX, term.length()); j++){
                String prefix = term.substring(0,j);
                if(!myMap.containsKey(prefix)){
                    myMap.put(prefix, new ArrayList<>());
                    
                }
                myMap.get(prefix).add(new Term(term, weights[i]));
            }
        }
        for(List<Term> list: myMap.values()){
            Collections.sort(list, Comparator.comparing(Term::getWeight).reversed());
        }
    }
    

    @Override
    public int sizeInBytes() {
        if (mySize == 0){
            for(String k : myMap.keySet()){
                mySize += BYTES_PER_CHAR * k.length();
            }
            for (List<Term> termList : myMap.values()){
                for(Term t : termList){
                    mySize += BYTES_PER_DOUBLE +
                              BYTES_PER_CHAR * t.getWord().length();
                }
            }
        }
        return mySize;
    }  
}

