package Aula01.Singleton.Ex01Singleton;

import java.util.ArrayList;
import java.util.List;

public class LogGenerator {

    private static LogGenerator instance;

    private List<String> logs;

    private LogGenerator() {
    }

    public static LogGenerator getInstance() {
        if (instance == null) {
            instance = new LogGenerator();
        }
        return instance;
    }

    public List<String> getLogs() {
        if (logs == null) {
            logs = new ArrayList<>();
        }
        return logs;
    }
}
