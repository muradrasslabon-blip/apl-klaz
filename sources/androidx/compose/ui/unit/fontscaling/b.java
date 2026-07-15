package androidx.compose.ui.unit.fontscaling;

import androidx.collection.b1;
import androidx.collection.v;
import androidx.compose.ui.unit.i;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile b1 b = new b1(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.e(115, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.e(130, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.e(150, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.e(180, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.e(TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.d(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        i.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static a a(float f) {
        float fD;
        a cVar;
        float[] fArr = a;
        if (f < 1.03f) {
            return null;
        }
        int i = (int) (f * 100.0f);
        a aVar = (a) b.c(i);
        if (aVar != null) {
            return aVar;
        }
        b1 b1Var = b;
        if (b1Var.a) {
            v.a(b1Var);
        }
        int iA = androidx.collection.internal.a.a(b1Var.b, b1Var.d, i);
        if (iA >= 0) {
            return (a) b.g(iA);
        }
        int i2 = -(iA + 1);
        int i3 = i2 - 1;
        if (i2 >= b.f()) {
            c cVar2 = new c(new float[]{1.0f}, new float[]{f});
            b(f, cVar2);
            return cVar2;
        }
        if (i3 < 0) {
            cVar = new c(fArr, fArr);
            fD = 1.0f;
        } else {
            fD = b.d(i3) / 100.0f;
            cVar = (a) b.g(i3);
        }
        float fD2 = b.d(i2) / 100.0f;
        float fMax = (Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, fD == fD2 ? 0.0f : (f - fD) / (fD2 - fD))) * 1.0f) + BitmapDescriptorFactory.HUE_RED;
        a aVar2 = (a) b.g(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            float fB = cVar.b(f2);
            fArr2[i4] = ((aVar2.b(f2) - fB) * fMax) + fB;
        }
        c cVar3 = new c(fArr, fArr2);
        b(f, cVar3);
        return cVar3;
    }

    public static void b(float f, c cVar) {
        synchronized (c) {
            b1 b1VarClone = b.clone();
            b1VarClone.e((int) (f * 100.0f), cVar);
            b = b1VarClone;
        }
    }
}
