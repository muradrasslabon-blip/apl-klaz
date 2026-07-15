package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import com.google.android.gms.common.api.Api;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface z2 extends androidx.camera.core.internal.k, j1 {
    public static final g A0;
    public static final g B0;
    public static final g C0;
    public static final g D0;
    public static final g E0;
    public static final g F0;
    public static final g G0;
    public static final g q0 = new g("camerax.core.useCase.defaultSessionConfig", j2.class, null);
    public static final g r0 = new g("camerax.core.useCase.defaultCaptureConfig", u0.class, null);
    public static final g s0 = new g("camerax.core.useCase.sessionConfigUnpacker", androidx.camera.camera2.adapter.t.class, null);
    public static final g t0 = new g("camerax.core.useCase.captureConfigUnpacker", androidx.camera.camera2.adapter.s.class, null);
    public static final g u0;
    public static final g v0;
    public static final g w0;
    public static final g x0;
    public static final g y0;
    public static final g z0;

    static {
        Class cls = Integer.TYPE;
        u0 = new g("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        v0 = new g("camerax.core.useCase.sessionType", cls, null);
        w0 = new g("camerax.core.useCase.targetFrameRate", Range.class, null);
        x0 = new g("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class, null);
        y0 = new g("camerax.core.useCase.resolutionToMaxFrameRate", Map.class, null);
        Class cls2 = Boolean.TYPE;
        z0 = new g("camerax.core.useCase.zslDisabled", cls2, null);
        A0 = new g("camerax.core.useCase.highResolutionDisabled", cls2, null);
        B0 = new g("camerax.core.useCase.captureType", b3.class, null);
        C0 = new g("camerax.core.useCase.previewStabilizationMode", cls, null);
        D0 = new g("camerax.core.useCase.videoStabilizationMode", cls, null);
        E0 = new g("camerax.core.useCase.isVideoQualitySelectorDefault", Boolean.class, null);
        F0 = new g("camerax.core.useCase.takePictureManagerProvider", x2.class, null);
        G0 = new g("camerax.core.useCase.streamUseCase", m2.class, null);
    }

    default int m() {
        return ((Integer) h(D0, 0)).intValue();
    }

    default int o() {
        return ((Integer) h(C0, 0)).intValue();
    }

    default m2 u() {
        m2 m2Var = (m2) h(G0, m2.DEFAULT);
        Objects.requireNonNull(m2Var);
        return m2Var;
    }

    default b3 v() {
        return (b3) e(B0);
    }

    default int w(Size size) {
        Map map = (Map) h(y0, null);
        if (map == null || !map.containsKey(size)) {
            return Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        Integer num = (Integer) map.get(size);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
