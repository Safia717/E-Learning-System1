class OnlineCourse extends Course implements Enroll, Trackable {

    private String platform;
    private DiscountStrategy discount;

    public OnlineCourse(String id, String title, int duration, double fee,
                        String platform, DiscountStrategy discount) {
        super(id, title, duration, fee);
        this.platform = platform;
        this.discount = discount;
    }

    public double calculateFee() {
        double fee = getBaseFee() * getDuration();
        return discount.applyDiscount(fee); // ✔ Discount applied
    }

    public void enrollStudent(String name) {
        System.out.println(name + " enrolled online");
    }

    public void enrollStudent(String name, String email) {
        System.out.println(name + " (" + email + ")");
    }

    public void trackProgress(String name, int progress) {
        System.out.println(name + " progress: " + progress + "%");
    }
}

