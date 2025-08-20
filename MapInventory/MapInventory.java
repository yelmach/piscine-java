import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MapInventory {
    public static int getProductPrice(Map<String, Integer> inventory, String productId) {
        return inventory.getOrDefault(productId, -1);
    }

    public static List<String> getProductIdsByPrice(Map<String, Integer> inventory, int price) {
        List<String> productIds = new ArrayList<>();

        for (String key: inventory.keySet()) {
            if (inventory.get(key) == price) {
                productIds.add(key);
            }
        }

        return productIds;
    }
}