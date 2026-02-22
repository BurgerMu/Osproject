import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransferManager {
    private List<ScheduledTransfer> transfer;

    public TransferManager() {
        this.transfer = new ArrayList<>();
    }

    public void addTransfer(ScheduledTransfer t) { // Helper method
        this.transfer.add(t);
    }

    public void processTransfers(LocalDate today) {
        for (ScheduledTransfer t : transfer) {
            if (!t.isExecuted()) {
                t.execute(today);
            }
        }
    }
}