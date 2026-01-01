public class CartItem {
    private int productId;
    private String name;
    private double unitPrice;
    private int quantity;
    private boolean addedToCart;

    // Primary constructor
    public CartItem(String name, double unitPrice) {
        this.productId = (int) (Math.random() * 10000);
        this.name = name;
        setUnitPrice(unitPrice);
        this.quantity = 0;
        this.addedToCart = false;
    }

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("Unit price must be positive");
        }
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isAddedToCart() {
        return addedToCart;
    }

    public void addToCart() {
        if (!addedToCart) {
            addedToCart = true;
            quantity = 1;
        }
    }

    public void removeFromCart() {
        if (addedToCart) {
            addedToCart = false;
            quantity = 0;
        }
    }

    public void incrementQuantity() {
        if (addedToCart) {
            quantity++;
        }
    }

    public void decrementQuantity() {
        if (addedToCart && quantity > 1) {
            quantity--;
        }
    }

    public double getTotalPrice() {
        return unitPrice * quantity;
    }
}
