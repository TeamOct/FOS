package fos.misc.reactive.dependency;

public class SwitchDependency implements IDependency {
    protected boolean dirty = false;

    public void setDirty() {
        dirty = true;
    }

    @Override
    public boolean isDirty() {
        return dirty;
    }

    @Override
    public void clean() {
        dirty = false;
    }
}
