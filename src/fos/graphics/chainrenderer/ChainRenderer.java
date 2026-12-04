package fos.graphics.chainrenderer;

import arc.func.Cons;
import arc.func.Prov;
import arc.struct.Seq;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ChainRenderer {
    public static Builder builder() {
        return new Builder();
    }

    protected final Seq<ChainRendererStep> steps;

    public void draw() {
        try {
            steps.each(ChainRendererStep::draw);
        } catch (Exception e) {
            throw new ChainRendererException(e);
        }
    }

    public static class Builder { // TODO addons support (maybe call event on building)
        protected final Seq<ChainRendererStep> steps = new Seq<>();

        public Builder next(Cons<ChainRendererStep> next) {
            return next(ChainRendererStep::new, next);
        }

        public <T extends ChainRendererStep> Builder next(Prov<T> factory, Cons<T> next) {
            var out = factory.get();
            next.get(out);
            steps.add(out);
            return this;
        }

        public ChainRenderer build() {
            return new ChainRenderer(steps);
        }
    }
}
