package fos.graphics;

import arc.graphics.gl.FrameBuffer;
import arc.graphics.gl.Shader;
import arc.util.Disposable;
import fos.misc.reactive.dependency.IDependency;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class CacheBuffer implements Disposable {
    protected final IDependency dependency;

    protected final FrameBuffer buffer;

    public abstract void cacheRender();

    public void render(Shader shader) {
        if (dependency.isDirty()) {
            cacheRender();
            dependency.clean();
        }

        buffer.blit(shader);
    }

    @Override
    public void dispose() {
        buffer.dispose();
    }

    @Override
    public boolean isDisposed() {
        return buffer.isDisposed();
    }
}
