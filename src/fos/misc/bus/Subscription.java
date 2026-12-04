package fos.misc.bus;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class Subscription implements Runnable {
    protected final Runnable runnable;
    protected boolean aborted = false;

    public void abort() {
        aborted = true;
    }

    @Override
    public void run() {
        runnable.run();
    }
}
