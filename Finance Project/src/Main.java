import App.AppManager;
import App.ConsoleUI;
import App.TransactionManegment;
import App.UserManegment;
import data.TransactionRepository;
import data.TransactionsFileRepository;
import data.UserRepository;
import data.UsersFileRepository;

public class Main {
    public static void main(String[] args) {
        // Repos / services
        UserRepository usersRepo = new UsersFileRepository();
        TransactionRepository trasactionsRepo = new TransactionsFileRepository();
        UserManegment userService = new UserManegment(usersRepo); // if your ctor differs, adjust here
        TransactionManegment txService = new TransactionManegment(trasactionsRepo); // in-memory tx manager

        // Facade + UI
        AppManager app = new AppManager(userService, txService);
        new ConsoleUI(app).run();
    }
}
