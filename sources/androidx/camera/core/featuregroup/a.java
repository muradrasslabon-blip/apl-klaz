package androidx.camera.core.featuregroup;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[androidx.camera.core.featuregroup.impl.feature.b.values().length];
        try {
            iArr[androidx.camera.core.featuregroup.impl.feature.b.DYNAMIC_RANGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[androidx.camera.core.featuregroup.impl.feature.b.FPS_RANGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[androidx.camera.core.featuregroup.impl.feature.b.VIDEO_STABILIZATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[androidx.camera.core.featuregroup.impl.feature.b.IMAGE_FORMAT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[androidx.camera.core.featuregroup.impl.feature.b.RECORDING_QUALITY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
