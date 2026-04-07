interface DiscountStrategy {
    double applyDiscount(double fee);
}

class PercentageDiscount implements DiscountStrategy {
    public double applyDiscount(double fee) {
        return fee * 0.9; // 10% discount
    }
}

