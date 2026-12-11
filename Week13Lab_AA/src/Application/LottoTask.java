package Application;

public class LottoTask implements Runnable {

    private int runNumber;

    public LottoTask(int runNumber) {
        this.runNumber = runNumber;
    }

    @Override
    public void run() {

        System.out.println(
                "Running Lotto Task: "
                        + runNumber);

        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(
                "Finished Lotto Task: "
                        + runNumber);
    }
}