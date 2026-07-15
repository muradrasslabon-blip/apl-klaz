package androidx.camera.core.impl.utils;

import androidx.camera.core.impl.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[x.values().length];
        a = iArr;
        try {
            iArr[x.READY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[x.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[x.FIRED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
