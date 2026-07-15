package androidx.camera.core.impl;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface j1 extends c2 {
    public static final g d0;
    public static final g e0;
    public static final g f0;

    static {
        Class cls = Integer.TYPE;
        d0 = new g("camerax.core.imageInput.inputFormat", cls, null);
        e0 = new g("camerax.core.imageInput.secondaryInputFormat", cls, null);
        f0 = new g("camerax.core.imageInput.inputDynamicRange", androidx.camera.core.a0.class, null);
    }

    default int j() {
        return ((Integer) e(d0)).intValue();
    }

    default androidx.camera.core.a0 r() {
        androidx.camera.core.a0 a0Var = (androidx.camera.core.a0) h(f0, androidx.camera.core.a0.c);
        a0Var.getClass();
        return a0Var;
    }
}
