package domain;

import repository.Database;

import service.enums.PaymentMethod;
import service.enums.CurrentStatus;

import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import static service.enums.CurrentStatus.*;

public class Order extends BaseEntity {
    private Set<Product> completedList;
    private User buyer;
    private String deliveryAddress;
    private PaymentMethod paymentMethod;
    private CurrentStatus currentStatus;
    private final int id;

    private static int nextId = 1;

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public Order(Set<Product> completedList, User buyer, String deliveryAddress, PaymentMethod paymentMethod) {
        this.completedList = completedList;
        this.buyer = buyer;
        this.deliveryAddress = deliveryAddress;
        this.paymentMethod = paymentMethod;
        this.currentStatus = NEW;

        this.id = nextId++;

        Database.addOrder(buyer, this);
        startStatusTimer();
    }

    public int getId() {
        return id;
    }

    private void startStatusTimer() {
        Runnable updateTask = () -> {
            switch (this.currentStatus) {
                case NEW:
                    this.currentStatus = CurrentStatus.PROCESSED;
                    break;
                case PROCESSED:
                    this.currentStatus = SENT;
                    break;
                case SENT:
                    this.currentStatus = CurrentStatus.COMPLETED;
                    stopTimer();
                    break;
            }
        };

        scheduler.scheduleAtFixedRate(updateTask, 1, 1, TimeUnit.MINUTES);
    }

    public void stopTimer() {
        scheduler.shutdown();
    }

    public CurrentStatus getCurrentStatus() {
        return currentStatus;
    }

    @Override
    public String toString() {
        String result = " ";
        result += "\nUser: " + buyer.getLogin() +
                "\nDelivery address: " + deliveryAddress +
                "\nPayment method: " + paymentMethod +
                "\nCurrent status: " + currentStatus +
                "\n\n";
        for (Product product : completedList) {
            result += product + "\n\n";
        }
        return result;
    }
}
