import java.util.ArrayList;

public class Invoice {
    private String customerName;
    private String customerAddress;
    private ArrayList<LineItem> items = new ArrayList<>();

    public Invoice(String customerName, String customerAddress) {
        this.customerName = customerName;
        this.customerAddress = customerAddress;
    }

    public void addItem(LineItem item) {
        items.add(item);
    }

    public double getTotal() {
        double sum = 0;
        for (LineItem item : items)
            sum += item.getTotal();
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("INVOICE\n------------------\n");
        sb.append(customerName).append("\n").append(customerAddress).append("\n\n");

        for (LineItem item : items)
            sb.append(item.toString()).append("\n");

        sb.append("------------------\n");
        sb.append(String.format("TOTAL: $%.2f\n", getTotal()));
        return sb.toString();
    }
}
