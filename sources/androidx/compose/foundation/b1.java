package androidx.compose.foundation;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements androidx.compose.ui.graphics.t0 {
    public static final b1 b = new b1(0);
    public static final b1 c = new b1(1);
    public final /* synthetic */ int a;

    public /* synthetic */ b1(int i) {
        this.a = i;
    }

    @Override // androidx.compose.ui.graphics.t0
    public final androidx.compose.ui.graphics.m0 a(long j, androidx.compose.ui.unit.m mVar, androidx.compose.ui.unit.c cVar) {
        switch (this.a) {
            case 0:
                float fX = cVar.X(30.0f);
                return new androidx.compose.ui.graphics.k0(new androidx.compose.ui.geometry.c(BitmapDescriptorFactory.HUE_RED, -fX, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fX));
            default:
                float fX2 = cVar.X(30.0f);
                return new androidx.compose.ui.graphics.k0(new androidx.compose.ui.geometry.c(-fX2, BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (j >> 32)) + fX2, Float.intBitsToFloat((int) (j & 4294967295L))));
        }
    }
}
