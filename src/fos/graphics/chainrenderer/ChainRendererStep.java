package fos.graphics.chainrenderer;

import arc.func.Cons;
import lombok.Setter;

public class ChainRendererStep {
    @Setter
    protected Cons<ChainRendererStepContext> draw;

    @Setter
    protected String name;

    protected ChainRendererStepContext context = new ChainRendererStepContext();

    protected void draw() throws ChainRendererStepException {
        try {
            context.start();
            draw.get(context);
            context.end();
        } catch (Exception e) {
            throw new ChainRendererStepException(name, e);
        }
    }
}
