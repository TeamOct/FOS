package fos.graphics.chainrenderer;

public class ChainRendererStepException extends RuntimeException {
    public ChainRendererStepException(String name, Throwable cause) {
        super("Step %s threw an exception.".formatted(name), cause);
    }
}
