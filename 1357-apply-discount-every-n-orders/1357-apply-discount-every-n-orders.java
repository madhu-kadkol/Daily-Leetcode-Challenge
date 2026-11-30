class Cashier {
    private int n;
    private int discount;
    private int count = 0;
    private Map<Integer, Integer> prices;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.prices = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            this.prices.put(products[i], prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;
        for (int i = 0; i < product.length; i++) {
            total += (double) prices.get(product[i]) * amount[i];
        }
        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }
        return total;
    }
}
