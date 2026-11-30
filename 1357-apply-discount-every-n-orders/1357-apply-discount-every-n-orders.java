
class Cashier {

    int n;
    int dis;
    Map<Integer, Integer> mp;
    int cust_count;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.dis = discount;

        mp = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            mp.put(products[i], prices[i]);
        }

        cust_count = 0;
    }

    public double getBill(int[] product, int[] amount) {

        cust_count++;

        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {

            int id = product[i];

            bill += mp.get(id) * amount[i];
        }

        if (cust_count % n == 0) {
            bill = bill * (100 - dis) / 100.0;
        }

        return bill;
    }
}


/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */