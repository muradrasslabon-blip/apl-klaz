package androidx.camera.core.impl;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface z extends c2 {
    public static final g T = new g("camerax.core.camera.useCaseConfigFactory", c3.class, null);
    public static final g U = new g("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class, null);
    public static final g a0 = new g("camerax.core.camera.SessionProcessor", k2.class, null);
    public static final g b0 = new g("camerax.core.camera.isPostviewSupported", Boolean.class, null);
    public static final g c0 = new g("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class, null);

    default void n() {
        if (h(a0, null) == null) {
            return;
        }
        androidx.transition.l0.o();
    }
}
