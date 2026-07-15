package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o2 implements androidx.compose.ui.unit.c {
    public final /* synthetic */ androidx.compose.ui.unit.c a;
    public boolean b;
    public boolean c;
    public final kotlinx.coroutines.sync.c d = new kotlinx.coroutines.sync.c(false);

    public o2(androidx.compose.ui.unit.c cVar) {
        this.a = cVar;
    }

    @Override // androidx.compose.ui.unit.c
    public final float A0() {
        return this.a.A0();
    }

    @Override // androidx.compose.ui.unit.c
    public final float B0(float f) {
        return this.a.B0(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final long D(float f) {
        return this.a.D(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final int G0(long j) {
        return this.a.G0(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final long L0(long j) {
        return this.a.L0(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final int X(float f) {
        return this.a.X(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final float Z(long j) {
        return this.a.Z(j);
    }

    public final void a() {
        this.c = true;
        kotlinx.coroutines.sync.c cVar = this.d;
        if (cVar.d()) {
            cVar.e(null);
        }
    }

    public final void b() {
        this.b = true;
        kotlinx.coroutines.sync.c cVar = this.d;
        if (cVar.d()) {
            cVar.e(null);
        }
    }

    @Override // androidx.compose.ui.unit.c
    public final float c() {
        return this.a.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.jvm.internal.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.gestures.m2
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.gestures.m2 r0 = (androidx.compose.foundation.gestures.m2) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.m2 r0 = new androidx.compose.foundation.gestures.m2
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L2e
            if (r2 != r3) goto L27
            kotlin.p.n(r5)
            goto L3c
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L2e:
            kotlin.p.n(r5)
            r0.l = r3
            kotlinx.coroutines.sync.c r5 = r4.d
            java.lang.Object r5 = r5.a(r0)
            if (r5 != r1) goto L3c
            return r1
        L3c:
            r5 = 0
            r4.b = r5
            r4.c = r5
            kotlin.c0 r4 = kotlin.c0.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.o2.d(kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kotlin.coroutines.jvm.internal.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.gestures.n2
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.foundation.gestures.n2 r0 = (androidx.compose.foundation.gestures.n2) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.n2 r0 = new androidx.compose.foundation.gestures.n2
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            kotlinx.coroutines.sync.c r4 = r6.d
            r5 = 1
            if (r2 == 0) goto L30
            if (r2 != r5) goto L2a
            kotlin.p.n(r7)
            goto L44
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r6)
            return r3
        L30:
            kotlin.p.n(r7)
            boolean r7 = r6.b
            if (r7 != 0) goto L47
            boolean r7 = r6.c
            if (r7 != 0) goto L47
            r0.l = r5
            java.lang.Object r7 = r4.a(r0)
            if (r7 != r1) goto L44
            return r1
        L44:
            r4.e(r3)
        L47:
            boolean r6 = r6.b
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.o2.e(kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    @Override // androidx.compose.ui.unit.c
    public final long r(float f) {
        return this.a.r(f);
    }

    @Override // androidx.compose.ui.unit.c
    public final long s(long j) {
        return this.a.s(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final float v0(int i) {
        return this.a.v0(i);
    }

    @Override // androidx.compose.ui.unit.c
    public final float w(long j) {
        return this.a.w(j);
    }

    @Override // androidx.compose.ui.unit.c
    public final float x0(float f) {
        return this.a.x0(f);
    }
}
