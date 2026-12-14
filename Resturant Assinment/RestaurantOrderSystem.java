import java.util.Scanner;
class Node<T> {
    T data;
    Node<T> next;

    public Node(T data) {
        this.data = data;
        next = null;
    }
}
class EmptyQueueException extends RuntimeException {
    public EmptyQueueException() {
        super("Queue is empty");
    }
}
class Order {
    private int orderID;
    private String customer;
    private String food;
    private double price;

    public Order(int orderID, String customer,
                 String food, double price) {
        this.orderID = orderID;
        this.customer = customer;
        this.food = food;
        this.price = price;
    }
    public int getOrderID() {
        return orderID;
    }
    public String getCustomer() {
        return customer;
    }
    public String getFood() {
        return food;
    }
    public double getPrice() {
        return price;
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Order) {
            Order other = (Order) obj;
            return orderID == other.orderID;
        }
        return false;
    }
    @Override
    public String toString() {
        return "Order ID: " + orderID +
                " | Customer: " + customer +
                " | Food: " + food +
                " | Price: $" + String.format("%.2f", price);
    }
}

class LinkedQueue<T> {

    private Node<T> front;
    private Node<T> rear;
    private int count;

    public LinkedQueue() {
        front = null;
        rear = null;
        count = 0;
    }
    public void enqueue(T element) {
        Node<T> newNode = new Node<>(element);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear =newNode;
        }

        count++;
    }
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        T element = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        count--;
        return element;
    }
    public T first() {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return front.data;
    }
    public boolean isEmpty() {
        return front == null;
    }
    public int size() {
        return count;
    }
    public T search(T target) {
        Node<T> current = front;

        while (current != null) {
            if (current.data.equals(target)) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }
    @Override
    public String toString() {
        String result = "";
        Node<T> current = front;

        while (current != null) {
            result += current.data + "\n";
            current = current.next;
        }

        return result;
    }
}

public class RestaurantOrderSystem {
    private static LinkedQueue<Order> queue =
            new LinkedQueue<>();
    private static Scanner input = new Scanner(System.in);

    public static void addOrder() {
        System.out.print("Enter Order ID: ");
        int id = Integer.parseInt(input.nextLine());
        if (queue.search(new Order(id, "", "", 0)) != null) {
            System.out.println("Order ID already exists!");
            return;
        }
        System.out.print("Enter Customer Name: ");
        String customer = input.nextLine();
        System.out.print("Enter Food Name: ");
        String food = input.nextLine();
        System.out.print("Enter Price: ");
        double price = Double.parseDouble(input.nextLine());

        if (customer.trim().isEmpty() ||
                food.trim().isEmpty() || price <= 0) {
            System.out.println("Invalid order information!");
            return;
        }

        Order order = new Order(id, customer, food, price);

        queue.enqueue(order);

        System.out.println("Order Added Successfully!");
    }

    public static void displayAllOrders() {

        if (queue.isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("\n--- Pending Orders ---");
        System.out.println(queue);
    }
    public static void displayFirstOrder() {

        try {
            System.out.println("\nFirst Order:");
            System.out.println(queue.first());

        } catch (EmptyQueueException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void processFirstOrder() {

        try {
            Order order = queue.dequeue();

            System.out.println("\nOrder Processed Successfully!");
            System.out.println(order);

        } catch (EmptyQueueException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void searchOrder() {

        System.out.print("Enter Order ID: ");
        int id = Integer.parseInt(input.nextLine());

        Order order = queue.search(
                new Order(id, "", "", 0)
        );

        if (order != null) {
            System.out.println("\nOrder Found!");
            System.out.println(order);
        } else {
            System.out.println("Order Not Found!");
        }
    }


    public static void countPending() {
        System.out.println(
                "Pending Orders: " + queue.size()
        );
    }
    public static void displayLastOrder() {

        if (queue.isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        Order last = null;

        for (Order order : getOrders()) {
            last = order;
        }

        System.out.println("\nLast Order:");
        System.out.println(last);
    }

    public static java.util.ArrayList<Order> getOrders() {

        java.util.ArrayList<Order> orders =
                new java.util.ArrayList<>();

        LinkedQueue<Order> temp = new LinkedQueue<>();

        while (!queue.isEmpty()) {
            Order order = queue.dequeue();
            orders.add(order);
            temp.enqueue(order);
        }

        while (!temp.isEmpty()) {
            queue.enqueue(temp.dequeue());
        }

        return orders;
    }
    public static void clearAllOrders() {

        while (!queue.isEmpty()) {
            queue.dequeue();
        }

        System.out.println("All Orders Cleared!");
    }
    public static void main(String[] args) {

        // Initial Orders
        queue.enqueue(new Order(101, "Ahmed", "Rice", 5.00));
        queue.enqueue(new Order(102, "Amina", "Pizza", 8.00));
        queue.enqueue(new Order(103, "Ali", "Pasta", 6.00));

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" RESTAURANT ORDER MANAGEMENT");
            System.out.println("================================");

            System.out.println("1. Add New Order");
            System.out.println("2. Display All Orders");
            System.out.println("3. Display First Order");
            System.out.println("4. Display Last Order");
            System.out.println("5. Process First Order");
            System.out.println("6. Search Order");
            System.out.println("7. Count Pending Orders");
            System.out.println("8. Remaining Orders");
            System.out.println("9. Clear All Orders");
            System.out.println("0. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1:
                    addOrder();
                    break;

                case 2:
                    displayAllOrders();
                    break;

                case 3:
                    displayFirstOrder();
                    break;

                case 4:
                    displayLastOrder();
                    break;

                case 5:
                    processFirstOrder();
                    break;

                case 6:
                    searchOrder();
                    break;

                case 7:
                    countPending();
                    break;
                    case 8:
                    displayAllOrders();
                    break;

                case 9:
                    clearAllOrders();
                    break;

                case 0:
                    System.out.println("Program Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 0);
        input.close();
    }
}
