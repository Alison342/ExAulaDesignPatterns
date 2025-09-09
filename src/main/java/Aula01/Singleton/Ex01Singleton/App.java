package Aula01.Singleton.Ex01Singleton;

public class App {
    public static void main(String[] args) {

        addNewLog("log 01");
        addNewLog("log 02");
        addNewLog("log 03");

        printAllLogs();
    }

    public static void addNewLog(String log) {
        LogGenerator generator = LogGenerator.getInstance();
        generator.getLogs().add(log);
    }

    public static void printAllLogs() {
        LogGenerator generator = LogGenerator.getInstance();

        for (String log : generator.getLogs()) {
            int logIndex = generator.getLogs().indexOf(log) + 1;
            int logsAmount = generator.getLogs().size();

            System.out.println(String.format("Imprimindo Arquivo Log %s de %s: %s", logIndex, logsAmount, log));
        }
    }
}
