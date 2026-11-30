import java.util.HashMap;
import java.util.Map;

class Cashier {
    // Frequency of orders before a discount is applied
    private final int n;
    // Percentage discount (e.g., 10 means 10% off)
    private final int discount;
    // Tracks how many customers/orders have been processed so far
    private int orderCount;
    // Maps each product ID to its price for O(1) lookup during billing
    private final Map<Integer, Integer> priceMap;

    /**
     * Initializes the Cashier with order frequency n, discount percentage,
     * and parallel arrays of product IDs and their corresponding prices.
     */
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.orderCount = 0;
        this.priceMap = new HashMap<>(products.length);

        // Store product ID -> price mappings
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    /**
     * Calculates the bill for a customer's purchased products and amounts,
     * applying the discount on every nth customer/order.
     */
    public double getBill(int[] product, int[] amount) {
        orderCount++;

        // Calculate subtotal: sum of amount[j] * price of product[j]
        long subtotal = 0;
        for (int j = 0; j < product.length; j++) {
            int unitPrice = priceMap.get(product[j]);
            subtotal += (long) amount[j] * unitPrice;
        }

        // Apply discount if this is the nth order
        if (orderCount % n == 0) {
            return subtotal * ((100.0 - discount) / 100.0);
        }

        return subtotal;
    }
}