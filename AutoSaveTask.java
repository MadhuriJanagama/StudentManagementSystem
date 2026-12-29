package studentmanagement;

public class AutoSaveTask implements Runnable {
    private final StudentManager manager;

    public AutoSaveTask(StudentManager manager) {
        this.manager = manager;
    }

    @Override
    public void run() {
        System.out.println("[Background Thread] Auto saving...");
        manager.saveToFile();
    }
}
