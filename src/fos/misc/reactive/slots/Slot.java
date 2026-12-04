package fos.misc.reactive.slots;

import arc.util.Disposable;
import arc.util.Nullable;
import lombok.Getter;
import lombok.Setter;

public class Slot<T> implements Disposable {
    @Nullable
    @Getter
    @Setter
    protected T value;

    @Override
    public void dispose() {
        if (value instanceof Disposable disposable)
            disposable.dispose();
    }

    @Override
    public boolean isDisposed() {
        return !(value instanceof Disposable disposable) || disposable.isDisposed();
    }
}
