import java.util.*;

public class WeddingComplex {
    public static Map<String, String> createBestCouple(Map<String, List<String>> first, Map<String, List<String>> second) {
        Map<String, String> firstMatches = new HashMap<>();
        Map<String, String> secondMatches = new HashMap<>();

        Queue<String> freeMan = new LinkedList<>(first.keySet());

        Map<String, Integer> nextProposal = new HashMap<>();
        for (String person : first.keySet()) {
            nextProposal.put(person, 0);
        }

        while (!freeMan.isEmpty()) {
            String proposer = freeMan.poll();
            int proposalIndex = nextProposal.get(proposer);

            String target = first.get(proposer).get(proposalIndex);
            nextProposal.put(proposer, proposalIndex + 1);

            if (!secondMatches.containsKey(target)) {
                firstMatches.put(proposer, target);
                secondMatches.put(target, proposer);
            } else {
                String currentPartner = secondMatches.get(target);
                List<String> womenPrefs = second.get(target);
                
                if (womenPrefs.indexOf(currentPartner) > womenPrefs.indexOf(proposer)) {
                    firstMatches.remove(currentPartner);
                    firstMatches.put(proposer, target);
                    secondMatches.put(target, proposer);
                    freeMan.offer(currentPartner);
                } else {
                    freeMan.offer(proposer);
                }
            }
        }
        return firstMatches;
    }
}