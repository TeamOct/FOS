package fos.misc.reactive.slots;

import arc.func.Func;
import arc.func.Prov;
import arc.struct.Seq;
import arc.util.Disposable;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SlotManager implements Disposable {
    protected boolean coldCycle = true;
    protected Seq<Slot<?>> slots = new Seq<>();
    protected int idx;

    protected final Func<Object, Slot<?>> factory;

    public void reset() {
        slots.clear();
        coldCycle = true;
    }

    @Override
    public void dispose() {
        slots.each(Slot::dispose);
        reset();
    }

    @Override
    public boolean isDisposed() {
        return slots.allMatch(Slot::isDisposed);
    }

    public void start() {
        idx = 0;
    }

    public <T> T obtain(Prov<T> def) {
        if (idx == slots.size && !coldCycle)
            throw new RuntimeException();
        //noinspection unchecked - yeah, I know
        return (T) ((idx == slots.size ? slots.add(factory.get(def.get())).peek() : slots.get(idx)).value());
    }

    public void end() {
        if (coldCycle)
            coldCycle = false;
    }
}
