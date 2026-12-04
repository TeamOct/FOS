package fos.misc.bus;

import arc.struct.ObjectMap;
import arc.struct.Seq;

public class Bus {
    protected final ObjectMap<IEvent, Seq<Subscription>> events = new ObjectMap<>();
    protected final ObjectMap<IEvent, Seq<Subscription>> defers = new ObjectMap<>();

    public Subscription on(IEvent event, Runnable runnable) {
        var set = events.get(event);

        if (set == null) throw new RuntimeException("Event is not registered.");

        var sub = new Subscription(runnable);
        set.add(sub);
        return sub;
    }

    public Subscription defer(IEvent event, Runnable runnable) {
        var seq = defers.get(event);

        if (seq == null) throw new RuntimeException("Event is not registered.");

        var sub = new Subscription(runnable);
        seq.add(sub);
        return sub;
    }

    public void fire(IEvent event) {
        try {
            if (!events.containsKey(event))
                throw new RuntimeException("Event is not registered.");

            var dSeq = defers.get(event);
            var dSeqSize = dSeq.size;
            for (int i = 0; i < dSeqSize; i++) {
                var sub = dSeq.get(i);
                if (!sub.aborted)
                    sub.run();
            }
            dSeq.removeRange(0, dSeqSize-1);

            var eSeq = events.get(event);
            var eSeqSize = eSeq.size;
            for (int i = 0; i < eSeqSize; i++) {
                var sub = eSeq.get(i);
                if (!sub.aborted)
                    sub.run();
                if (sub.aborted) { // if subscriber aborted itself in its run
                    eSeq.remove(i--);
                    eSeqSize--;
                }
            }
        } catch (RuntimeException e) {
            throw new RuntimeException("Exception occurred in the bus %s while firing event %s.".formatted(this, event), e);
        }
    }

    public void register(IEvent event) {
        if (events.containsKey(event))
            throw new RuntimeException("Event is registered already.");

        events.put(event, new Seq<>());
        defers.put(event, new Seq<>());
    }

    public void unregister(IEvent event) {
        if (!events.containsKey(event))
            throw new RuntimeException("Event is not registered.");
        events.remove(event);
        defers.remove(event);
    }
}
