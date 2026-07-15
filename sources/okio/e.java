package okio;

import androidx.camera.camera2.pipe.g1;
import com.amazon.aps.shared.analytics.APSEvent;
import com.braze.l1;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements g, f, Cloneable, ByteChannel {
    public a0 a;
    public long b;

    @Override // okio.g
    public final long A0(long j, h hVar) {
        hVar.getClass();
        byte[] bArr = okio.internal.a.a;
        return okio.internal.a.a(this, hVar, 0L, j, hVar.d());
    }

    @Override // okio.g
    public final boolean B(long j, h hVar) {
        hVar.getClass();
        return v(j, hVar, hVar.d());
    }

    @Override // okio.d0
    public final void C(e eVar, long j) {
        a0 a0VarB;
        eVar.getClass();
        if (eVar == this) {
            com.google.gson.internal.b.n("source == this");
            return;
        }
        b.e(eVar.b, 0L, j);
        while (j > 0) {
            a0 a0Var = eVar.a;
            a0Var.getClass();
            int i = a0Var.c;
            a0 a0Var2 = eVar.a;
            a0Var2.getClass();
            long j2 = i - a0Var2.b;
            int i2 = 0;
            if (j < j2) {
                a0 a0Var3 = this.a;
                a0 a0Var4 = a0Var3 != null ? a0Var3.g : null;
                if (a0Var4 != null && a0Var4.e) {
                    if ((((long) a0Var4.c) + j) - ((long) (a0Var4.d ? 0 : a0Var4.b)) <= 8192) {
                        a0 a0Var5 = eVar.a;
                        a0Var5.getClass();
                        a0Var5.d(a0Var4, (int) j);
                        eVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                a0 a0Var6 = eVar.a;
                a0Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > a0Var6.c - a0Var6.b) {
                    com.google.gson.internal.b.n("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    a0VarB = a0Var6.c();
                } else {
                    a0VarB = b0.b();
                    byte[] bArr = a0Var6.a;
                    byte[] bArr2 = a0VarB.a;
                    int i4 = a0Var6.b;
                    kotlin.collections.q.e(0, i4, i4 + i3, bArr, bArr2);
                }
                a0VarB.c = a0VarB.b + i3;
                a0Var6.b += i3;
                a0 a0Var7 = a0Var6.g;
                a0Var7.getClass();
                a0Var7.b(a0VarB);
                eVar.a = a0VarB;
            }
            a0 a0Var8 = eVar.a;
            a0Var8.getClass();
            long j3 = a0Var8.c - a0Var8.b;
            eVar.a = a0Var8.a();
            a0 a0Var9 = this.a;
            if (a0Var9 == null) {
                this.a = a0Var8;
                a0Var8.g = a0Var8;
                a0Var8.f = a0Var8;
            } else {
                a0 a0Var10 = a0Var9.g;
                a0Var10.getClass();
                a0Var10.b(a0Var8);
                a0 a0Var11 = a0Var8.g;
                if (a0Var11 == a0Var8) {
                    l1.a("cannot compact");
                    return;
                }
                a0Var11.getClass();
                if (a0Var11.e) {
                    int i5 = a0Var8.c - a0Var8.b;
                    a0 a0Var12 = a0Var8.g;
                    a0Var12.getClass();
                    int i6 = 8192 - a0Var12.c;
                    a0 a0Var13 = a0Var8.g;
                    a0Var13.getClass();
                    if (!a0Var13.d) {
                        a0 a0Var14 = a0Var8.g;
                        a0Var14.getClass();
                        i2 = a0Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        a0 a0Var15 = a0Var8.g;
                        a0Var15.getClass();
                        a0Var8.d(a0Var15, i5);
                        a0Var8.a();
                        b0.a(a0Var8);
                    }
                }
            }
            eVar.b -= j3;
            this.b += j3;
            j -= j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        r0 = new okio.e();
        r0.X(r8);
        r0.U(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: ".concat(r0.J()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long D() throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.e.D():long");
    }

    @Override // okio.f
    public final long E(f0 f0Var) {
        f0Var.getClass();
        long j = 0;
        while (true) {
            long jI0 = f0Var.I0(this, 8192L);
            if (jI0 == -1) {
                return j;
            }
            j += jI0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d A[EDGE_INSN: B:43:0x008d->B:37:0x008d BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long F() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L94
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            okio.a0 r6 = r14.a
            r6.getClass()
            byte[] r7 = r6.a
            int r8 = r6.b
            int r9 = r6.c
        L16:
            if (r8 >= r9) goto L79
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L25
            r11 = 57
            if (r10 > r11) goto L25
            int r11 = r10 + (-48)
            goto L3a
        L25:
            r11 = 97
            if (r10 < r11) goto L30
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L30
            int r11 = r10 + (-87)
            goto L3a
        L30:
            r11 = 65
            if (r10 < r11) goto L65
            r11 = 70
            if (r10 > r11) goto L65
            int r11 = r10 + (-55)
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L16
        L4a:
            okio.e r14 = new okio.e
            r14.<init>()
            r14.Y(r4)
            r14.U(r10)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r14 = r14.J()
            java.lang.String r1 = "Number too large: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        L65:
            if (r0 == 0) goto L69
            r1 = 1
            goto L79
        L69:
            java.lang.NumberFormatException r14 = new java.lang.NumberFormatException
            java.lang.String r0 = okio.b.h(r10)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r14.<init>(r0)
            throw r14
        L79:
            if (r8 != r9) goto L85
            okio.a0 r7 = r6.a()
            r14.a = r7
            okio.b0.a(r6)
            goto L87
        L85:
            r6.b = r8
        L87:
            if (r1 != 0) goto L8d
            okio.a0 r6 = r14.a
            if (r6 != 0) goto Lb
        L8d:
            long r1 = r14.b
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.b = r1
            return r4
        L94:
            okhttp3.internal.f.b()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.e.F():long");
    }

    @Override // okio.f
    public final /* bridge */ /* synthetic */ f F0(h hVar) {
        S(hVar);
        return this;
    }

    public final short G() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public final String H(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.o(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            okhttp3.internal.f.b();
            return null;
        }
        if (j == 0) {
            return "";
        }
        a0 a0Var = this.a;
        a0Var.getClass();
        int i = a0Var.b;
        if (((long) i) + j > a0Var.c) {
            return new String(y(j), charset);
        }
        int i2 = (int) j;
        String str = new String(a0Var.a, i, i2, charset);
        int i3 = a0Var.b + i2;
        a0Var.b = i3;
        this.b -= j;
        if (i3 == a0Var.c) {
            this.a = a0Var.a();
            b0.a(a0Var);
        }
        return str;
    }

    @Override // okio.f0
    public final long I0(e eVar, long j) {
        eVar.getClass();
        if (j < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.o(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        eVar.C(this, j);
        return j;
    }

    public final String J() {
        return H(this.b, kotlin.text.a.a);
    }

    @Override // okio.g
    public final long J0(d0 d0Var) {
        long j = this.b;
        if (j > 0) {
            d0Var.C(this, j);
        }
        return j;
    }

    public final int K() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.b == 0) {
            okhttp3.internal.f.b();
            return 0;
        }
        byte bM = m(0L);
        if ((bM & 128) == 0) {
            i = bM & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bM & 224) == 192) {
            i = bM & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bM & 240) == 224) {
            i = bM & 15;
            i2 = 3;
            i3 = APSEvent.EXCEPTION_LOG_SIZE;
        } else {
            if ((bM & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bM & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.b < j) {
            StringBuilder sbZ = androidx.appcompat.app.s.z(i2, "size < ", ": ");
            sbZ.append(this.b);
            sbZ.append(" (to read code point prefixed 0x");
            sbZ.append(b.h(bM));
            sbZ.append(')');
            throw new EOFException(sbZ.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bM2 = m(j2);
            if ((bM2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bM2 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    @Override // okio.g
    public final String M() {
        return u(Long.MAX_VALUE);
    }

    public final h O(int i) {
        if (i == 0) {
            return h.d;
        }
        b.e(this.b, 0L, i);
        a0 a0Var = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            a0Var.getClass();
            int i5 = a0Var.c;
            int i6 = a0Var.b;
            if (i5 == i6) {
                okhttp3.internal.f.f("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            a0Var = a0Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        a0 a0Var2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            a0Var2.getClass();
            bArr[i7] = a0Var2.a;
            i2 += a0Var2.c - a0Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = a0Var2.b;
            a0Var2.d = true;
            i7++;
            a0Var2 = a0Var2.f;
        }
        return new c0(bArr, iArr);
    }

    public final a0 Q(int i) {
        if (i < 1 || i > 8192) {
            com.google.gson.internal.b.n("unexpected capacity");
            return null;
        }
        a0 a0Var = this.a;
        if (a0Var == null) {
            a0 a0VarB = b0.b();
            this.a = a0VarB;
            a0VarB.g = a0VarB;
            a0VarB.f = a0VarB;
            return a0VarB;
        }
        a0 a0Var2 = a0Var.g;
        a0Var2.getClass();
        if (a0Var2.c + i <= 8192 && a0Var2.e) {
            return a0Var2;
        }
        a0 a0VarB2 = b0.b();
        a0Var2.b(a0VarB2);
        return a0VarB2;
    }

    @Override // okio.f
    public final /* bridge */ /* synthetic */ f R(long j) {
        X(j);
        return this;
    }

    public final void S(h hVar) {
        hVar.getClass();
        hVar.s(this, hVar.d());
    }

    @Override // okio.g
    public final InputStream T0() {
        return new io.ktor.client.plugins.j(this, 2);
    }

    public final void U(int i) {
        a0 a0VarQ = Q(1);
        byte[] bArr = a0VarQ.a;
        int i2 = a0VarQ.c;
        a0VarQ.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
    }

    @Override // okio.g
    public final int U0(u uVar) throws EOFException {
        uVar.getClass();
        int iD = okio.internal.a.d(this, uVar, false);
        if (iD == -1) {
            return -1;
        }
        skip(uVar.a[iD].d());
        return iD;
    }

    @Override // okio.g
    public final h V(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.o(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            okhttp3.internal.f.b();
            return null;
        }
        if (j < 4096) {
            return new h(y(j));
        }
        h hVarO = O((int) j);
        skip(j);
        return hVarO;
    }

    public final void X(long j) {
        boolean z;
        if (j == 0) {
            U(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                j0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = okio.internal.a.a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > okio.internal.a.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        a0 a0VarQ = Q(i);
        byte[] bArr2 = a0VarQ.a;
        int i2 = a0VarQ.c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = okio.internal.a.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        a0VarQ.c += i;
        this.b += (long) i;
    }

    public final void Y(long j) {
        if (j == 0) {
            U(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        a0 a0VarQ = Q(i);
        byte[] bArr = a0VarQ.a;
        int i2 = a0VarQ.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = okio.internal.a.a[(int) (15 & j)];
            j >>>= 4;
        }
        a0VarQ.c += i;
        this.b += (long) i;
    }

    public final void Z(int i) {
        a0 a0VarQ = Q(4);
        byte[] bArr = a0VarQ.a;
        int i2 = a0VarQ.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        a0VarQ.c = i2 + 4;
        this.b += 4;
    }

    public final void a() throws EOFException {
        skip(this.b);
    }

    public final void b0(int i) {
        a0 a0VarQ = Q(2);
        byte[] bArr = a0VarQ.a;
        int i2 = a0VarQ.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        a0VarQ.c = i2 + 2;
        this.b += 2;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final e clone() {
        e eVar = new e();
        if (this.b == 0) {
            return eVar;
        }
        a0 a0Var = this.a;
        a0Var.getClass();
        a0 a0VarC = a0Var.c();
        eVar.a = a0VarC;
        a0VarC.g = a0VarC;
        a0VarC.f = a0VarC;
        for (a0 a0Var2 = a0Var.f; a0Var2 != a0Var; a0Var2 = a0Var2.f) {
            a0 a0Var3 = a0VarC.g;
            a0Var3.getClass();
            a0Var2.getClass();
            a0Var3.b(a0Var2.c());
        }
        eVar.b = this.b;
        return eVar;
    }

    @Override // okio.g
    public final byte[] d0() {
        return y(this.b);
    }

    public final long e() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        a0 a0Var = this.a;
        a0Var.getClass();
        a0 a0Var2 = a0Var.g;
        a0Var2.getClass();
        int i = a0Var2.c;
        return (i >= 8192 || !a0Var2.e) ? j : j - ((long) (i - a0Var2.b));
    }

    public final boolean e0() {
        return this.b == 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        long j = this.b;
        e eVar = (e) obj;
        if (j != eVar.b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        a0 a0Var = this.a;
        a0Var.getClass();
        a0 a0Var2 = eVar.a;
        a0Var2.getClass();
        int i = a0Var.b;
        int i2 = a0Var2.b;
        long j2 = 0;
        while (j2 < this.b) {
            long jMin = Math.min(a0Var.c - i, a0Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (a0Var.a[i] != a0Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == a0Var.c) {
                a0Var = a0Var.f;
                a0Var.getClass();
                i = a0Var.b;
            }
            if (i2 == a0Var2.c) {
                a0Var2 = a0Var2.f;
                a0Var2.getClass();
                i2 = a0Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // okio.f0
    public final h0 f() {
        return h0.d;
    }

    public final void g(e eVar, long j, long j2) {
        eVar.getClass();
        long j3 = j;
        b.e(this.b, j3, j2);
        if (j2 == 0) {
            return;
        }
        eVar.b += j2;
        a0 a0Var = this.a;
        while (true) {
            a0Var.getClass();
            long j4 = a0Var.c - a0Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            a0Var = a0Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            a0Var.getClass();
            a0 a0VarC = a0Var.c();
            int i = a0VarC.b + ((int) j3);
            a0VarC.b = i;
            a0VarC.c = Math.min(i + ((int) j5), a0VarC.c);
            a0 a0Var2 = eVar.a;
            if (a0Var2 == null) {
                a0VarC.g = a0VarC;
                a0VarC.f = a0VarC;
                eVar.a = a0VarC;
            } else {
                a0 a0Var3 = a0Var2.g;
                a0Var3.getClass();
                a0Var3.b(a0VarC);
            }
            j5 -= (long) (a0VarC.c - a0VarC.b);
            a0Var = a0Var.f;
            j3 = 0;
        }
    }

    public final void g0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.l(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            okhttp3.internal.f.o(g1.m(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            okhttp3.internal.f.e(str.length(), androidx.appcompat.app.s.z(i2, "endIndex > string.length: ", " > "));
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                a0 a0VarQ = Q(1);
                byte[] bArr = a0VarQ.a;
                int i3 = a0VarQ.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = a0VarQ.c;
                int i6 = (i3 + i) - i5;
                a0VarQ.c = i5 + i6;
                this.b += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    a0 a0VarQ2 = Q(2);
                    byte[] bArr2 = a0VarQ2.a;
                    int i7 = a0VarQ2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | UserVerificationMethods.USER_VERIFY_PATTERN);
                    a0VarQ2.c = i7 + 2;
                    this.b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    a0 a0VarQ3 = Q(3);
                    byte[] bArr3 = a0VarQ3.a;
                    int i8 = a0VarQ3.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | UserVerificationMethods.USER_VERIFY_PATTERN);
                    a0VarQ3.c = i8 + 3;
                    this.b += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        U(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        a0 a0VarQ4 = Q(4);
                        byte[] bArr4 = a0VarQ4.a;
                        int i11 = a0VarQ4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                        a0VarQ4.c = i11 + 4;
                        this.b += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @Override // okio.g
    public final void h(long j) throws EOFException {
        if (this.b >= j) {
            return;
        }
        okhttp3.internal.f.b();
    }

    public final int hashCode() {
        a0 a0Var = this.a;
        if (a0Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = a0Var.c;
            for (int i3 = a0Var.b; i3 < i2; i3++) {
                i = (i * 31) + a0Var.a[i3];
            }
            a0Var = a0Var.f;
            a0Var.getClass();
        } while (a0Var != this.a);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final void j0(String str) {
        str.getClass();
        g0(0, str.length(), str);
    }

    @Override // okio.f
    public final /* bridge */ /* synthetic */ f k0(int i, byte[] bArr) {
        write(bArr, 0, i);
        return this;
    }

    public final void l0(int i) {
        if (i < 128) {
            U(i);
            return;
        }
        if (i < 2048) {
            a0 a0VarQ = Q(2);
            byte[] bArr = a0VarQ.a;
            int i2 = a0VarQ.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
            a0VarQ.c = i2 + 2;
            this.b += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            U(63);
            return;
        }
        if (i < 65536) {
            a0 a0VarQ2 = Q(3);
            byte[] bArr2 = a0VarQ2.a;
            int i3 = a0VarQ2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
            bArr2[i3 + 2] = (byte) ((i & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
            a0VarQ2.c = i3 + 3;
            this.b += 3;
            return;
        }
        if (i > 1114111) {
            com.google.gson.internal.b.n("Unexpected code point: 0x".concat(b.i(i)));
            return;
        }
        a0 a0VarQ3 = Q(4);
        byte[] bArr3 = a0VarQ3.a;
        int i4 = a0VarQ3.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
        bArr3[i4 + 3] = (byte) ((i & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
        a0VarQ3.c = i4 + 4;
        this.b += 4;
    }

    public final byte m(long j) {
        b.e(this.b, j, 1L);
        a0 a0Var = this.a;
        a0Var.getClass();
        long j2 = this.b;
        if (j2 - j < j) {
            while (j2 > j) {
                a0Var = a0Var.g;
                a0Var.getClass();
                j2 -= (long) (a0Var.c - a0Var.b);
            }
            return a0Var.a[(int) ((((long) a0Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = a0Var.c;
            int i2 = a0Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return a0Var.a[(int) ((((long) i2) + j) - j3)];
            }
            a0Var = a0Var.f;
            a0Var.getClass();
            j3 = j4;
        }
    }

    public final long p(byte b, long j, long j2) {
        a0 a0Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.b);
            androidx.compose.material.c.y(sb, " fromIndex=", j, " toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.b;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (a0Var = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                a0Var = a0Var.g;
                a0Var.getClass();
                j4 -= (long) (a0Var.c - a0Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = a0Var.a;
                int iMin = (int) Math.min(a0Var.c, (((long) a0Var.b) + j2) - j4);
                for (int i = (int) ((((long) a0Var.b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - a0Var.b)) + j4;
                    }
                }
                j4 += (long) (a0Var.c - a0Var.b);
                a0Var = a0Var.f;
                a0Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (a0Var.c - a0Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            a0Var = a0Var.f;
            a0Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = a0Var.a;
            int iMin2 = (int) Math.min(a0Var.c, (((long) a0Var.b) + j2) - j3);
            for (int i2 = (int) ((((long) a0Var.b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - a0Var.b)) + j3;
                }
            }
            j3 += (long) (a0Var.c - a0Var.b);
            a0Var = a0Var.f;
            a0Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // okio.g
    public final String p0(Charset charset) {
        charset.getClass();
        return H(this.b, charset);
    }

    @Override // okio.g
    public final z peek() {
        return new z(new x(this));
    }

    @Override // okio.g
    public final void q(e eVar, long j) throws EOFException {
        long j2 = this.b;
        if (j2 >= j) {
            eVar.C(this, j);
        } else {
            eVar.C(this, j2);
            okhttp3.internal.f.b();
        }
    }

    public final long r(long j, h hVar) {
        hVar.getClass();
        long j2 = 0;
        if (j < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.o(j, "fromIndex < 0: "));
            return 0L;
        }
        a0 a0Var = this.a;
        if (a0Var == null) {
            return -1L;
        }
        long j3 = this.b;
        if (j3 - j < j) {
            while (j3 > j) {
                a0Var = a0Var.g;
                a0Var.getClass();
                j3 -= (long) (a0Var.c - a0Var.b);
            }
            if (hVar.d() == 2) {
                byte bI = hVar.i(0);
                byte bI2 = hVar.i(1);
                while (j3 < this.b) {
                    byte[] bArr = a0Var.a;
                    int i = a0Var.c;
                    for (int i2 = (int) ((((long) a0Var.b) + j) - j3); i2 < i; i2++) {
                        byte b = bArr[i2];
                        if (b == bI || b == bI2) {
                            return ((long) (i2 - a0Var.b)) + j3;
                        }
                    }
                    j3 += (long) (a0Var.c - a0Var.b);
                    a0Var = a0Var.f;
                    a0Var.getClass();
                    j = j3;
                }
            } else {
                byte[] bArrH = hVar.h();
                while (j3 < this.b) {
                    byte[] bArr2 = a0Var.a;
                    int i3 = a0Var.c;
                    for (int i4 = (int) ((((long) a0Var.b) + j) - j3); i4 < i3; i4++) {
                        byte b2 = bArr2[i4];
                        for (byte b3 : bArrH) {
                            if (b2 == b3) {
                                return ((long) (i4 - a0Var.b)) + j3;
                            }
                        }
                    }
                    j3 += (long) (a0Var.c - a0Var.b);
                    a0Var = a0Var.f;
                    a0Var.getClass();
                    j = j3;
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (a0Var.c - a0Var.b)) + j2;
            if (j4 > j) {
                break;
            }
            a0Var = a0Var.f;
            a0Var.getClass();
            j2 = j4;
        }
        if (hVar.d() == 2) {
            byte bI3 = hVar.i(0);
            byte bI4 = hVar.i(1);
            while (j2 < this.b) {
                byte[] bArr3 = a0Var.a;
                int i5 = a0Var.c;
                for (int i6 = (int) ((((long) a0Var.b) + j) - j2); i6 < i5; i6++) {
                    byte b4 = bArr3[i6];
                    if (b4 == bI3 || b4 == bI4) {
                        return ((long) (i6 - a0Var.b)) + j2;
                    }
                }
                j2 += (long) (a0Var.c - a0Var.b);
                a0Var = a0Var.f;
                a0Var.getClass();
                j = j2;
            }
        } else {
            byte[] bArrH2 = hVar.h();
            while (j2 < this.b) {
                byte[] bArr4 = a0Var.a;
                int i7 = a0Var.c;
                for (int i8 = (int) ((((long) a0Var.b) + j) - j2); i8 < i7; i8++) {
                    byte b5 = bArr4[i8];
                    for (byte b6 : bArrH2) {
                        if (b5 == b6) {
                            return ((long) (i8 - a0Var.b)) + j2;
                        }
                    }
                }
                j2 += (long) (a0Var.c - a0Var.b);
                a0Var = a0Var.f;
                a0Var.getClass();
                j = j2;
            }
        }
        return -1L;
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        b.e(bArr.length, i, i2);
        a0 a0Var = this.a;
        if (a0Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, a0Var.c - a0Var.b);
        byte[] bArr2 = a0Var.a;
        int i3 = a0Var.b;
        kotlin.collections.q.e(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = a0Var.b + iMin;
        a0Var.b = i4;
        this.b -= (long) iMin;
        if (i4 == a0Var.c) {
            this.a = a0Var.a();
            b0.a(a0Var);
        }
        return iMin;
    }

    @Override // okio.g
    public final byte readByte() {
        if (this.b == 0) {
            okhttp3.internal.f.b();
            return (byte) 0;
        }
        a0 a0Var = this.a;
        a0Var.getClass();
        int i = a0Var.b;
        int i2 = a0Var.c;
        int i3 = i + 1;
        byte b = a0Var.a[i];
        this.b--;
        if (i3 != i2) {
            a0Var.b = i3;
            return b;
        }
        this.a = a0Var.a();
        b0.a(a0Var);
        return b;
    }

    @Override // okio.g
    public final int readInt() throws EOFException {
        if (this.b < 4) {
            okhttp3.internal.f.b();
            return 0;
        }
        a0 a0Var = this.a;
        a0Var.getClass();
        int i = a0Var.b;
        int i2 = a0Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = a0Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.b -= 4;
        if (i5 != i2) {
            a0Var.b = i5;
            return i6;
        }
        this.a = a0Var.a();
        b0.a(a0Var);
        return i6;
    }

    @Override // okio.g
    public final short readShort() throws EOFException {
        if (this.b < 2) {
            okhttp3.internal.f.b();
            return (short) 0;
        }
        a0 a0Var = this.a;
        a0Var.getClass();
        int i = a0Var.b;
        int i2 = a0Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = a0Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.b -= 2;
        if (i5 == i2) {
            this.a = a0Var.a();
            b0.a(a0Var);
        } else {
            a0Var.b = i5;
        }
        return (short) i6;
    }

    @Override // okio.g
    public final boolean request(long j) {
        return this.b >= j;
    }

    @Override // okio.g
    public final long s(h hVar) {
        hVar.getClass();
        return r(0L, hVar);
    }

    @Override // okio.g
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            a0 a0Var = this.a;
            if (a0Var == null) {
                okhttp3.internal.f.b();
                return;
            }
            int iMin = (int) Math.min(j, a0Var.c - a0Var.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            int i = a0Var.b + iMin;
            a0Var.b = i;
            if (i == a0Var.c) {
                this.a = a0Var.a();
                b0.a(a0Var);
            }
        }
    }

    public final String toString() {
        long j = this.b;
        if (j <= 2147483647L) {
            return O((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.b).toString());
    }

    @Override // okio.g
    public final String u(long j) throws EOFException {
        if (j < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.o(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jP = p((byte) 10, 0L, j2);
        if (jP != -1) {
            return okio.internal.a.c(this, jP);
        }
        if (j2 < this.b && m(j2 - 1) == 13 && m(j2) == 10) {
            return okio.internal.a.c(this, j2);
        }
        e eVar = new e();
        g(eVar, 0L, Math.min(32L, this.b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b, j) + " content=" + eVar.V(eVar.b).e() + (char) 8230);
    }

    public final boolean v(long j, h hVar, int i) {
        hVar.getClass();
        if (i >= 0 && j >= 0 && ((long) i) + j <= this.b && i <= hVar.d()) {
            return i == 0 || okio.internal.a.a(this, hVar, j, j + 1, i) != -1;
        }
        return false;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        b.e(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            a0 a0VarQ = Q(1);
            int iMin = Math.min(i3 - i, 8192 - a0VarQ.c);
            int i4 = i + iMin;
            kotlin.collections.q.e(a0VarQ.c, i, i4, bArr, a0VarQ.a);
            a0VarQ.c += iMin;
            i = i4;
        }
        this.b += j;
    }

    @Override // okio.f
    public final /* bridge */ /* synthetic */ f writeByte(int i) {
        U(i);
        return this;
    }

    @Override // okio.f
    public final /* bridge */ /* synthetic */ f writeInt(int i) {
        Z(i);
        return this;
    }

    @Override // okio.f
    public final /* bridge */ /* synthetic */ f writeShort(int i) {
        b0(i);
        return this;
    }

    public final byte[] y(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.o(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            okhttp3.internal.f.b();
            return null;
        }
        byte[] bArr = new byte[(int) j];
        int i = 0;
        while (true) {
            if (i < bArr.length) {
                int i2 = read(bArr, i, bArr.length - i);
                if (i2 == -1) {
                    okhttp3.internal.f.b();
                    break;
                }
                i += i2;
            } else {
                break;
            }
        }
        return bArr;
    }

    @Override // okio.f
    public final /* bridge */ /* synthetic */ f z(String str) {
        j0(str);
        return this;
    }

    @Override // okio.g, okio.f
    public final e c() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, okio.d0
    public final void close() {
    }

    @Override // okio.f, okio.d0, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            a0 a0VarQ = Q(1);
            int iMin = Math.min(i, 8192 - a0VarQ.c);
            byteBuffer.get(a0VarQ.a, a0VarQ.c, iMin);
            i -= iMin;
            a0VarQ.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    @Override // okio.f
    public final f write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        a0 a0Var = this.a;
        if (a0Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), a0Var.c - a0Var.b);
        byteBuffer.put(a0Var.a, a0Var.b, iMin);
        int i = a0Var.b + iMin;
        a0Var.b = i;
        this.b -= (long) iMin;
        if (i == a0Var.c) {
            this.a = a0Var.a();
            b0.a(a0Var);
        }
        return iMin;
    }
}
