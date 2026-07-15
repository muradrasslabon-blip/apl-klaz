package androidx.compose.ui.unit;

import androidx.camera.camera2.impl.z;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface c {
    float A0();

    default float B0(float f) {
        return c() * f;
    }

    default long D(float f) {
        return r(x0(f));
    }

    default int G0(long j) {
        return Math.round(Z(j));
    }

    default long L0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fB0 = B0(h.b(j));
        float fB02 = B0(h.a(j));
        return (((long) Float.floatToRawIntBits(fB0)) << 32) | (((long) Float.floatToRawIntBits(fB02)) & 4294967295L);
    }

    default int X(float f) {
        float fB0 = B0(f);
        return Float.isInfinite(fB0) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : Math.round(fB0);
    }

    default float Z(long j) {
        if (!p.a(o.b(j), 4294967296L)) {
            i.b("Only Sp can convert to Px");
        }
        return B0(w(j));
    }

    float c();

    default long r(float f) {
        float[] fArr = androidx.compose.ui.unit.fontscaling.b.a;
        if (A0() < 1.03f) {
            return androidx.camera.core.impl.utils.executor.g.f0(4294967296L, f / A0());
        }
        androidx.compose.ui.unit.fontscaling.a aVarA = androidx.compose.ui.unit.fontscaling.b.a(A0());
        return androidx.camera.core.impl.utils.executor.g.f0(4294967296L, aVarA != null ? aVarA.a(f) : f / A0());
    }

    default long s(long j) {
        if (j != 9205357640488583168L) {
            return z.c(x0(Float.intBitsToFloat((int) (j >> 32))), x0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default float v0(int i) {
        return i / c();
    }

    default float w(long j) {
        if (!p.a(o.b(j), 4294967296L)) {
            i.b("Only Sp can convert to Px");
        }
        float[] fArr = androidx.compose.ui.unit.fontscaling.b.a;
        if (A0() < 1.03f) {
            return A0() * o.c(j);
        }
        androidx.compose.ui.unit.fontscaling.a aVarA = androidx.compose.ui.unit.fontscaling.b.a(A0());
        if (aVarA != null) {
            return aVarA.b(o.c(j));
        }
        return A0() * o.c(j);
    }

    default float x0(float f) {
        return f / c();
    }
}
