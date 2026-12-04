package fos.graphics.chainrenderer;

public class ChainRendererException extends RuntimeException {
    public ChainRendererException(Throwable cause) {
        super("Exception occurred in the FOS chain renderer.", cause);
    }
}
