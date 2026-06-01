import repository.TransactionRepository;
import service.ExpenseService;
import ui.MainFrame;

public class App {
    public static void main(String[] args) {

        TransactionRepository repo = new TransactionRepository();
        ExpenseService service = new ExpenseService(repo);

        new MainFrame(service).setVisible(true);
    }
}