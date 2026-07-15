package androidx.compose.foundation.gestures;

import android.os.SystemClock;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d4 implements com.google.android.exoplayer2.extractor.k, com.google.android.exoplayer2.extractor.l {
    public final /* synthetic */ int a;
    public long b;
    public Object c;

    public d4(com.google.android.exoplayer2.extractor.k kVar, long j) {
        this.a = 5;
        this.c = kVar;
        com.google.android.exoplayer2.util.a.f(kVar.getPosition() >= j);
        this.b = j;
    }

    public void A(Exception exc) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
            this.b = 100 + jElapsedRealtime;
        }
        if (jElapsedRealtime >= this.b) {
            Exception exc2 = (Exception) this.c;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.c;
            this.c = null;
            throw exc3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void a(int i, int i2, byte[] bArr) {
        ((com.google.android.exoplayer2.extractor.k) this.c).a(i, i2, bArr);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public int b(int i, int i2, byte[] bArr) {
        return ((com.google.android.exoplayer2.extractor.k) this.c).b(i, i2, bArr);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((com.google.android.exoplayer2.extractor.k) this.c).c(bArr, 0, i2, z);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void e() {
        ((com.google.android.exoplayer2.extractor.k) this.c).e();
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((com.google.android.exoplayer2.extractor.k) this.c).f(bArr, 0, i2, z);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long g() {
        return ((com.google.android.exoplayer2.extractor.k) this.c).g() - this.b;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long getLength() {
        return ((com.google.android.exoplayer2.extractor.k) this.c).getLength() - this.b;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long getPosition() {
        return ((com.google.android.exoplayer2.extractor.k) this.c).getPosition() - this.b;
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public void h(com.google.android.exoplayer2.extractor.s sVar) {
        ((com.google.android.exoplayer2.extractor.l) this.c).h(new com.google.android.exoplayer2.extractor.jpeg.c(this, sVar));
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void i(int i) {
        ((com.google.android.exoplayer2.extractor.k) this.c).i(i);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void j(int i) {
        ((com.google.android.exoplayer2.extractor.k) this.c).j(i);
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public void l() {
        ((com.google.android.exoplayer2.extractor.l) this.c).l();
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public int m() {
        return ((com.google.android.exoplayer2.extractor.k) this.c).m();
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public com.google.android.exoplayer2.extractor.v n(int i, int i2) {
        return ((com.google.android.exoplayer2.extractor.l) this.c).n(i, i2);
    }

    public long p(long j, long j2, float f) {
        long jI = androidx.compose.ui.geometry.b.i(this.b, androidx.compose.ui.geometry.b.h(j, j2));
        this.b = jI;
        if ((((l2) this.c) == null ? androidx.compose.ui.geometry.b.d(jI) : Math.abs(v(jI))) < f) {
            return 9205357640488583168L;
        }
        l2 l2Var = (l2) this.c;
        long j3 = this.b;
        if (l2Var == null) {
            return androidx.compose.ui.geometry.b.h(this.b, androidx.compose.ui.geometry.b.j(androidx.compose.ui.geometry.b.b(j3, androidx.compose.ui.geometry.b.d(j3)), f));
        }
        float fV = v(j3) - (Math.signum(v(this.b)) * f);
        long j4 = this.b;
        l2 l2Var2 = (l2) this.c;
        l2 l2Var3 = l2.Horizontal;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (l2Var2 == l2Var3 ? j4 & 4294967295L : j4 >> 32));
        if (((l2) this.c) == l2Var3) {
            return (((long) Float.floatToRawIntBits(fV)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fV)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
    }

    public void q(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        d4 d4Var = (d4) this.c;
        if (d4Var != null) {
            d4Var.q(i - 64);
        }
    }

    public int r(int i) {
        d4 d4Var = (d4) this.c;
        if (d4Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.b);
        }
        return Long.bitCount(this.b) + d4Var.r(i - 64);
    }

    @Override // com.google.android.exoplayer2.upstream.f
    public int read(byte[] bArr, int i, int i2) {
        return ((com.google.android.exoplayer2.extractor.k) this.c).read(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void readFully(byte[] bArr, int i, int i2) {
        ((com.google.android.exoplayer2.extractor.k) this.c).readFully(bArr, i, i2);
    }

    public void s() {
        if (((d4) this.c) == null) {
            this.c = new d4();
        }
    }

    public boolean t(int i) {
        if (i < 64) {
            return ((1 << i) & this.b) != 0;
        }
        s();
        return ((d4) this.c).t(i - 64);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r14 = this;
            int r0 = r14.a
            switch(r0) {
                case 1: goto L3a;
                case 2: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r14 = super.toString()
            return r14
        La:
            java.lang.Object r0 = r14.c
            androidx.compose.foundation.gestures.d4 r0 = (androidx.compose.foundation.gestures.d4) r0
            if (r0 != 0) goto L17
            long r0 = r14.b
            java.lang.String r14 = java.lang.Long.toBinaryString(r0)
            goto L39
        L17:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r14.c
            androidx.compose.foundation.gestures.d4 r1 = (androidx.compose.foundation.gestures.d4) r1
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = "xx"
            r0.append(r1)
            long r1 = r14.b
            java.lang.String r14 = java.lang.Long.toBinaryString(r1)
            r0.append(r14)
            java.lang.String r14 = r0.toString()
        L39:
            return r14
        L3a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BitVector ["
            r0.<init>(r1)
            java.lang.Object r1 = r14.c
            long[] r1 = (long[]) r1
            int r1 = r1.length
            int r1 = r1 + 2
            r2 = 64
            int r1 = r1 * r2
            r3 = 1
            r4 = 0
            r5 = r4
        L4e:
            if (r5 >= r1) goto L93
            r6 = 0
            r8 = 1
            if (r5 >= r2) goto L5f
            long r10 = r14.b
            long r8 = r8 << r5
            long r8 = r8 & r10
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 == 0) goto L90
            goto L85
        L5f:
            r10 = 128(0x80, float:1.8E-43)
            if (r5 >= r10) goto L6c
            int r10 = r5 + (-64)
            long r8 = r8 << r10
            long r8 = r8 & r6
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 == 0) goto L90
            goto L85
        L6c:
            java.lang.Object r10 = r14.c
            long[] r10 = (long[]) r10
            int r11 = r10.length
            if (r11 != 0) goto L74
            goto L90
        L74:
            int r12 = r5 / 64
            int r12 = r12 + (-2)
            if (r12 < r11) goto L7b
            goto L90
        L7b:
            int r11 = r5 % 64
            r12 = r10[r12]
            long r8 = r8 << r11
            long r8 = r8 & r12
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 == 0) goto L90
        L85:
            if (r3 != 0) goto L8c
            java.lang.String r3 = ", "
            r0.append(r3)
        L8c:
            r0.append(r5)
            r3 = r4
        L90:
            int r5 = r5 + 1
            goto L4e
        L93:
            r14 = 93
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.d4.toString():java.lang.String");
    }

    public void u(int i, boolean z) {
        if (i >= 64) {
            s();
            ((d4) this.c).u(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            z(i);
        } else {
            q(i);
        }
        if (z2 || ((d4) this.c) != null) {
            s();
            ((d4) this.c).u(0, z2);
        }
    }

    public float v(long j) {
        return Float.intBitsToFloat((int) (((l2) this.c) == l2.Horizontal ? j >> 32 : j & 4294967295L));
    }

    public int w(int i) {
        int iNumberOfTrailingZeros;
        if (i < 64 && (iNumberOfTrailingZeros = Long.numberOfTrailingZeros(((~this.b) >>> i) << i)) < 64) {
            return iNumberOfTrailingZeros;
        }
        if (i < 128) {
            int i2 = i - 64;
            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(((~0L) >>> i2) << i2);
            if (iNumberOfTrailingZeros2 < 64) {
                return iNumberOfTrailingZeros2 + 64;
            }
        }
        int iMax = Math.max(i, UserVerificationMethods.USER_VERIFY_PATTERN);
        int i3 = (iMax / 64) - 2;
        long[] jArr = (long[]) this.c;
        int length = jArr.length;
        for (int i4 = i3; i4 < length; i4++) {
            long j = ~jArr[i4];
            if (i4 == i3) {
                int i5 = iMax % 64;
                j = (j >>> i5) << i5;
            }
            int iNumberOfTrailingZeros3 = Long.numberOfTrailingZeros(j);
            if (iNumberOfTrailingZeros3 < 64) {
                return androidx.camera.camera2.adapter.b0.k(i4, 64, UserVerificationMethods.USER_VERIFY_PATTERN, iNumberOfTrailingZeros3);
            }
        }
        return Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    public boolean x(int i) {
        if (i >= 64) {
            s();
            return ((d4) this.c).x(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        d4 d4Var = (d4) this.c;
        if (d4Var != null) {
            if (d4Var.t(0)) {
                z(63);
            }
            ((d4) this.c).x(0);
        }
        return z;
    }

    public void y() {
        this.b = 0L;
        d4 d4Var = (d4) this.c;
        if (d4Var != null) {
            d4Var.y();
        }
    }

    public void z(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            s();
            ((d4) this.c).z(i - 64);
        }
    }

    public /* synthetic */ d4(Object obj, int i, long j) {
        this.a = i;
        this.b = j;
        this.c = obj;
    }

    public d4(okio.z zVar) {
        this.a = 7;
        zVar.getClass();
        this.c = zVar;
        this.b = 262144L;
    }

    public /* synthetic */ d4(int i) {
        this.a = i;
    }

    public d4() {
        this.a = 2;
        this.b = 0L;
    }

    public d4(long j, l2 l2Var) {
        this.a = 0;
        this.c = l2Var;
        this.b = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d4(l2 l2Var, int i) {
        this(0L, (i & 1) != 0 ? null : l2Var);
        this.a = 0;
    }
}
