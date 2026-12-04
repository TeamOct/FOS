package fos.misc.reactive.dependency;

public interface ProvDependency extends IDependency {
    @Override
    default void clean() {}
}
