import java.util.*;

public class KeepTheChange {
    public static List<Integer> computeChange(int amount, Set<Integer> coins) {
        if (amount == 0) {
            return new ArrayList<>();
        }
        
        int[] minCoins = new int[amount + 1];
        int[] parent = new int[amount + 1];
        
        Arrays.fill(minCoins, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        minCoins[0] = 0;
        
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i && minCoins[i - coin] != Integer.MAX_VALUE) {
                    if (minCoins[i - coin] + 1 < minCoins[i]) {
                        minCoins[i] = minCoins[i - coin] + 1;
                        parent[i] = coin;
                    }
                }
            }
        }
        
        if (minCoins[amount] == Integer.MAX_VALUE) {
            return new ArrayList<>();
        }
        
        List<Integer> result = new ArrayList<>();
        int current = amount;
        while (current > 0) {
            int coin = parent[current];
            result.add(coin);
            current -= coin;
        }
        
        result.sort(Collections.reverseOrder());
        
        return result;
    }
}