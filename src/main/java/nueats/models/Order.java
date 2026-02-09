package nueats.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Order {

    private final IntegerProperty id;
    private final ObjectProperty<User> user;
    private final ObservableList<CartItem> items;
    private final DoubleProperty total;
    private final StringProperty status;
    private final ObjectProperty<LocalDateTime> orderDate;
    private final StringProperty paymentMethod;

    public Order(int id, User user, ObservableList<CartItem> items, double total) {
        this.id = new SimpleIntegerProperty(id);
        this.user = new SimpleObjectProperty<>(user);
        this.items = FXCollections.observableArrayList(items);
        this.total = new SimpleDoubleProperty(total);
        this.status = new SimpleStringProperty("Pending"); // Must match DB ENUM
        this.orderDate = new SimpleObjectProperty<>(LocalDateTime.now());
        this.paymentMethod = new SimpleStringProperty("Cash");
    }

    // ================= ID =================
    public int getId() { return id.get(); }
    public void setId(int value) { id.set(value); }
    public IntegerProperty idProperty() { return id; }

    // ================= USER =================
    public User getUser() { return user.get(); }
    public void setUser(User value) { user.set(value); }
    public ObjectProperty<User> userProperty() { return user; }

    // ================= ITEMS =================
    public ObservableList<CartItem> getItems() { return items; }

    public void addItem(CartItem item) {
        items.add(item);
        recalculateTotal();
    }

    public void removeItem(CartItem item) {
        items.remove(item);
        recalculateTotal();
    }

    // ================= TOTAL =================
    public double getTotal() { return total.get(); }
    public void setTotal(double value) { total.set(value); }
    public DoubleProperty totalProperty() { return total; }

    public void recalculateTotal() {
        double sum = 0;
        for (CartItem item : items) {
            sum += item.getMenuItem().getPrice() * item.getQuantity();
        }
        total.set(sum);
    }

    // ================= STATUS =================
    public String getStatus() { return status.get(); }
    public void setStatus(String value) { status.set(value); }
    public StringProperty statusProperty() { return status; }

    // ================= DATE =================
    public LocalDateTime getOrderDate() { return orderDate.get(); }
    public void setOrderDate(LocalDateTime value) { orderDate.set(value); }
    public ObjectProperty<LocalDateTime> orderDateProperty() { return orderDate; }

    public String getFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return orderDate.get().format(formatter);
    }

    // ================= PAYMENT =================
    public String getPaymentMethod() { return paymentMethod.get(); }
    public void setPaymentMethod(String value) { paymentMethod.set(value); }
    public StringProperty paymentMethodProperty() { return paymentMethod; }
}
