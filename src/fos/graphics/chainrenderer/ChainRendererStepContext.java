package fos.graphics.chainrenderer;

import arc.func.Prov;
import arc.util.Disposable;
import fos.misc.reactive.slots.Slot;
import fos.misc.reactive.slots.SlotManager;

public class ChainRendererStepContext implements Disposable {
    protected SlotManager slots = new SlotManager(value -> {
        var out = new Slot<>();
        out.value(value);
        return out;
    });

    protected boolean requestReset = false;

    public void reset() {
        requestReset = true;
    }

    public void start() {
        slots.start();
    }

    public <T> T use(Prov<T> def) {
        return slots.obtain(def);
    }

    public void end() {
        slots.end();

        if (requestReset) {
            slots.reset();
            requestReset = false;
        }
    }

    @Override
    public void dispose() {
        slots.dispose();
    }

    @Override
    public boolean isDisposed() {
        return slots.isDisposed();
    }
}
