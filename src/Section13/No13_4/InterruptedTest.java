package Section13.No13_4;

public class InterruptedTest implements Runnable{
    private boolean isContinue = true;
    @Override
    public void run() {
        while (isContinue) {
            System.out.println(Thread.currentThread().getName() + " 运行中...");
        }
        System.out.println(Thread.currentThread().getName() + " 结束运行");
    }
    public void setContinue() {
        this.isContinue = true;
    }
}
