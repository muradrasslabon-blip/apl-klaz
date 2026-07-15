package androidx.camera.core.featuregroup.impl;

import androidx.camera.core.impl.b3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[b3.values().length];
        try {
            iArr[b3.IMAGE_ANALYSIS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[b3.IMAGE_CAPTURE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[b3.PREVIEW.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[b3.VIDEO_CAPTURE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[b3.STREAM_SHARING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
        int[] iArr2 = new int[androidx.camera.core.featuregroup.impl.feature.b.values().length];
        try {
            iArr2[androidx.camera.core.featuregroup.impl.feature.b.DYNAMIC_RANGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[androidx.camera.core.featuregroup.impl.feature.b.FPS_RANGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[androidx.camera.core.featuregroup.impl.feature.b.VIDEO_STABILIZATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[androidx.camera.core.featuregroup.impl.feature.b.IMAGE_FORMAT.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[androidx.camera.core.featuregroup.impl.feature.b.RECORDING_QUALITY.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        b = iArr2;
    }
}
