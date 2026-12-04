package fos.misc.reactive.dependency;

public interface IDependency {
    boolean isDirty();

    void clean();
}
