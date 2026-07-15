package androidx.compose.foundation.shape;

import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.unit.m;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.n;
import okhttp3.internal.platform.android.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements t0 {
    public final a a;
    public final a b;
    public final a c;
    public final a d;

    public e(a aVar, a aVar2, a aVar3, a aVar4) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
    }

    public static e b(e eVar, a aVar, a aVar2, a aVar3, a aVar4, int i) {
        if ((i & 1) != 0) {
            aVar = eVar.a;
        }
        if ((i & 2) != 0) {
            aVar2 = eVar.b;
        }
        if ((i & 4) != 0) {
            aVar3 = eVar.c;
        }
        if ((i & 8) != 0) {
            aVar4 = eVar.d;
        }
        eVar.getClass();
        return new e(aVar, aVar2, aVar3, aVar4);
    }

    @Override // androidx.compose.ui.graphics.t0
    public final m0 a(long j, m mVar, androidx.compose.ui.unit.c cVar) {
        float fA = this.a.a(j, cVar);
        float fA2 = this.b.a(j, cVar);
        float fA3 = this.c.a(j, cVar);
        float fA4 = this.d.a(j, cVar);
        float fC = androidx.compose.ui.geometry.e.c(j);
        float f = fA + fA4;
        if (f > fC) {
            float f2 = fC / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fC) {
            float f4 = fC / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < BitmapDescriptorFactory.HUE_RED || fA2 < BitmapDescriptorFactory.HUE_RED || fA3 < BitmapDescriptorFactory.HUE_RED || fA4 < BitmapDescriptorFactory.HUE_RED) {
            androidx.compose.foundation.internal.a.a("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!");
        }
        if (fA + fA2 + fA3 + fA4 == BitmapDescriptorFactory.HUE_RED) {
            return new k0(kotlin.math.a.p(0L, j));
        }
        androidx.compose.ui.geometry.c cVarP = kotlin.math.a.p(0L, j);
        m mVar2 = m.Ltr;
        float f5 = mVar == mVar2 ? fA : fA2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (((long) Float.floatToRawIntBits(f5)) << 32);
        if (mVar == mVar2) {
            fA = fA2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) & 4294967295L) | (((long) Float.floatToRawIntBits(fA)) << 32);
        float f6 = mVar == mVar2 ? fA3 : fA4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (mVar != mVar2) {
            fA4 = fA3;
        }
        return new l0(g.m(cVarP, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fA4)) << 32) | (((long) Float.floatToRawIntBits(fA4)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return n.d(this.a, eVar.a) && n.d(this.b, eVar.b) && n.d(this.c, eVar.c) && n.d(this.d, eVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ')';
    }
}
