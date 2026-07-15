package androidx.compose.material.pullrefresh;

import androidx.camera.camera2.pipe.compat.q3;
import androidx.compose.foundation.gestures.f3;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements androidx.compose.ui.input.nestedscroll.a {
    public final q3 a;
    public final f3 b;

    public h(q3 q3Var, f3 f3Var) {
        this.a = q3Var;
        this.b = f3Var;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long F(int i, long j) {
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= BitmapDescriptorFactory.HUE_RED) {
            return 0L;
        }
        float fFloatValue = ((Number) this.a.invoke(Float.valueOf(Float.intBitsToFloat(i2)))).floatValue();
        return (((long) Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue)) & 4294967295L);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F0(long r5, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.material.pullrefresh.g
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.material.pullrefresh.g r0 = (androidx.compose.material.pullrefresh.g) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L1a
        L13:
            androidx.compose.material.pullrefresh.g r0 = new androidx.compose.material.pullrefresh.g
            kotlin.coroutines.jvm.internal.c r7 = (kotlin.coroutines.jvm.internal.c) r7
            r0.<init>(r4, r7)
        L1a:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.p.n(r7)
            goto L47
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L30:
            kotlin.p.n(r7)
            float r5 = androidx.compose.ui.unit.q.c(r5)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            r0.l = r3
            androidx.compose.foundation.gestures.f3 r4 = r4.b
            java.lang.Object r7 = r4.invoke(r6, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            java.lang.Number r7 = (java.lang.Number) r7
            float r4 = r7.floatValue()
            r5 = 0
            long r4 = androidx.constraintlayout.compose.a.n(r5, r4)
            androidx.compose.ui.unit.q r6 = new androidx.compose.ui.unit.q
            r6.<init>(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.pullrefresh.h.F0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long V(int i, long j, long j2) {
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) <= BitmapDescriptorFactory.HUE_RED) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(((Number) this.a.invoke(Float.valueOf(Float.intBitsToFloat(i2)))).floatValue())) & 4294967295L) | (Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED) << 32);
    }
}
