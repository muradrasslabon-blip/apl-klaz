package kotlinx.io;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import com.braze.l1;
import java.io.EOFException;
import java.io.Flushable;
import kotlin.collections.q;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements i, AutoCloseable, Flushable {
    public g a;
    public g b;
    public long c;

    public final void D(byte b) {
        g gVarV = v(1);
        byte[] bArr = gVarV.a;
        int i = gVarV.c;
        gVarV.c = i + 1;
        bArr[i] = b;
        this.c++;
    }

    public final byte a(long j) {
        long j2 = 0;
        if (j < 0 || j >= this.c) {
            com.google.gson.internal.b.v(b0.b(this.c, "))", androidx.compose.material.c.m("position (", ") is not within the range [0..size(", j)));
            return (byte) 0;
        }
        g gVar = this.a;
        if (j == 0) {
            gVar.getClass();
            return gVar.c(0);
        }
        gVar.getClass();
        long j3 = this.c;
        if (j3 - j < j) {
            g gVar2 = this.b;
            while (gVar2 != null && j3 > j) {
                j3 -= (long) (gVar2.c - gVar2.b);
                if (j3 <= j) {
                    break;
                }
                gVar2 = gVar2.g;
            }
            gVar2.getClass();
            return gVar2.c((int) (j - j3));
        }
        g gVar3 = this.a;
        while (gVar3 != null) {
            long j4 = ((long) (gVar3.c - gVar3.b)) + j2;
            if (j4 > j) {
                break;
            }
            gVar3 = gVar3.f;
            j2 = j4;
        }
        gVar3.getClass();
        return gVar3.c((int) (j - j2));
    }

    public final int d(int i, int i2, byte[] bArr) {
        j.a(bArr.length, i, i2);
        g gVar = this.a;
        if (gVar == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, gVar.b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = gVar.a;
        int i4 = gVar.b;
        q.e(i, i4, i4 + i3, bArr2, bArr);
        gVar.b += i3;
        this.c -= (long) iMin;
        if (gVar.b() == 0) {
            g();
        }
        return iMin;
    }

    public final void e(a aVar, long j) throws EOFException {
        aVar.getClass();
        if (j < 0) {
            okhttp3.internal.f.o(androidx.compose.material.c.h("byteCount (", ") < 0", j));
            return;
        }
        long j2 = this.c;
        if (j2 >= j) {
            aVar.y(this, j);
        } else {
            aVar.y(this, j2);
            throw new EOFException(b0.b(this.c, " bytes were written.", androidx.compose.material.c.m("Buffer exhausted before writing ", " bytes. Only ", j)));
        }
    }

    @Override // kotlinx.io.i
    public final boolean e0() {
        return this.c == 0;
    }

    public final void g() {
        g gVar = this.a;
        gVar.getClass();
        g gVar2 = gVar.f;
        this.a = gVar2;
        if (gVar2 == null) {
            this.b = null;
        } else {
            gVar2.g = null;
        }
        gVar.f = null;
        h.a(gVar);
    }

    @Override // kotlinx.io.i
    public final void h(long j) throws EOFException {
        if (j < 0) {
            okhttp3.internal.f.o(s.o(j, "byteCount: "));
            return;
        }
        if (this.c >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.c + ", required: " + j + ')');
    }

    @Override // kotlinx.io.d
    public final long h0(a aVar, long j) {
        aVar.getClass();
        if (j < 0) {
            okhttp3.internal.f.o(androidx.compose.material.c.h("byteCount (", ") < 0", j));
            return 0L;
        }
        long j2 = this.c;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        aVar.y(this, j);
        return j;
    }

    public final /* synthetic */ void m() {
        g gVar = this.b;
        gVar.getClass();
        g gVar2 = gVar.g;
        this.b = gVar2;
        if (gVar2 == null) {
            this.a = null;
        } else {
            gVar2.f = null;
        }
        gVar.g = null;
        h.a(gVar);
    }

    public final long p(d dVar) {
        dVar.getClass();
        long j = 0;
        while (true) {
            long jH0 = dVar.h0(this, 8192L);
            if (jH0 == -1) {
                return j;
            }
            j += jH0;
        }
    }

    @Override // kotlinx.io.i
    public final e peek() {
        return new e(new c(this));
    }

    public final long r(a aVar) {
        aVar.getClass();
        long j = this.c;
        if (j > 0) {
            aVar.y(this, j);
        }
        return j;
    }

    @Override // kotlinx.io.i
    public final byte readByte() throws EOFException {
        g gVar = this.a;
        if (gVar == null) {
            throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.c + ", required: 1)");
        }
        int iB = gVar.b();
        if (iB == 0) {
            g();
            return readByte();
        }
        byte[] bArr = gVar.a;
        int i = gVar.b;
        gVar.b = i + 1;
        byte b = bArr[i];
        this.c--;
        if (iB == 1) {
            g();
        }
        return b;
    }

    @Override // kotlinx.io.i
    public final boolean request(long j) {
        if (j >= 0) {
            return this.c >= j;
        }
        okhttp3.internal.f.o(androidx.compose.material.c.h("byteCount: ", " < 0", j));
        return false;
    }

    public final void skip(long j) throws EOFException {
        if (j < 0) {
            okhttp3.internal.f.o(androidx.compose.material.c.h("byteCount (", ") < 0", j));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            g gVar = this.a;
            if (gVar == null) {
                throw new EOFException(androidx.compose.material.c.h("Buffer exhausted before skipping ", " bytes.", j));
            }
            int iMin = (int) Math.min(j2, gVar.c - gVar.b);
            long j3 = iMin;
            this.c -= j3;
            j2 -= j3;
            int i = gVar.b + iMin;
            gVar.b = i;
            if (i == gVar.c) {
                g();
            }
        }
    }

    public final String toString() {
        long j = this.c;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.c > 64 ? 1 : 0));
        int i = 0;
        for (g gVar = this.a; gVar != null; gVar = gVar.f) {
            int i2 = 0;
            while (i < iMin && i2 < gVar.b()) {
                int i3 = i2 + 1;
                byte bC = gVar.c(i2);
                i++;
                char[] cArr = j.a;
                sb.append(cArr[(bC >> 4) & 15]);
                sb.append(cArr[bC & 15]);
                i2 = i3;
            }
        }
        if (this.c > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.c + " hex=" + ((Object) sb) + ')';
    }

    public final /* synthetic */ g v(int i) {
        if (i < 1 || i > 8192) {
            okhttp3.internal.f.o(s.m(i, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        g gVar = this.b;
        if (gVar == null) {
            g gVarB = h.b();
            this.a = gVarB;
            this.b = gVarB;
            return gVarB;
        }
        if (gVar.c + i <= 8192 && gVar.e) {
            return gVar;
        }
        g gVarB2 = h.b();
        gVar.e(gVarB2);
        this.b = gVarB2;
        return gVarB2;
    }

    public final void w(int i, byte[] bArr) {
        bArr.getClass();
        j.a(bArr.length, 0L, i);
        int i2 = 0;
        while (i2 < i) {
            g gVarV = v(1);
            int iMin = Math.min(i - i2, gVarV.a()) + i2;
            q.e(gVarV.c, i2, iMin, bArr, gVarV.a);
            gVarV.c = (iMin - i2) + gVarV.c;
            i2 = iMin;
        }
        this.c += (long) i;
    }

    public final void y(a aVar, long j) {
        g gVarB;
        if (aVar == this) {
            com.google.gson.internal.b.n("source == this");
            return;
        }
        long j2 = aVar.c;
        if (0 > j2 || j2 < j || j < 0) {
            com.google.gson.internal.b.n(b0.b(j2, "))", androidx.compose.material.c.m("offset (0) and byteCount (", ") are not within the range [0..size(", j)));
        }
        while (j > 0) {
            aVar.a.getClass();
            int i = 0;
            if (j < r0.b()) {
                g gVar = this.b;
                if (gVar != null && gVar.e) {
                    long j3 = ((long) gVar.c) + j;
                    f fVar = gVar.d;
                    if (j3 - ((long) ((fVar == null || fVar.a <= 0) ? gVar.b : 0)) <= 8192) {
                        g gVar2 = aVar.a;
                        gVar2.getClass();
                        gVar2.g(gVar, (int) j);
                        aVar.c -= j;
                        this.c += j;
                        return;
                    }
                }
                g gVar3 = aVar.a;
                gVar3.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > gVar3.c - gVar3.b) {
                    com.google.gson.internal.b.n("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    gVarB = gVar3.f();
                } else {
                    gVarB = h.b();
                    byte[] bArr = gVar3.a;
                    byte[] bArr2 = gVarB.a;
                    int i3 = gVar3.b;
                    q.e(0, i3, i3 + i2, bArr, bArr2);
                }
                gVarB.c = gVarB.b + i2;
                gVar3.b += i2;
                g gVar4 = gVar3.g;
                if (gVar4 != null) {
                    gVar4.e(gVarB);
                } else {
                    gVarB.f = gVar3;
                    gVar3.g = gVarB;
                }
                aVar.a = gVarB;
            }
            g gVar5 = aVar.a;
            gVar5.getClass();
            long jB = gVar5.b();
            g gVarD = gVar5.d();
            aVar.a = gVarD;
            if (gVarD == null) {
                aVar.b = null;
            }
            if (this.a == null) {
                this.a = gVar5;
                this.b = gVar5;
            } else {
                g gVar6 = this.b;
                gVar6.getClass();
                gVar6.e(gVar5);
                g gVar7 = gVar5.g;
                if (gVar7 == null) {
                    l1.a("cannot compact");
                    return;
                }
                if (gVar7.e) {
                    int i4 = gVar5.c - gVar5.b;
                    int i5 = 8192 - gVar7.c;
                    gVar7.getClass();
                    f fVar2 = gVar7.d;
                    if (fVar2 == null || fVar2.a <= 0) {
                        g gVar8 = gVar5.g;
                        gVar8.getClass();
                        i = gVar8.b;
                    }
                    if (i4 <= i5 + i) {
                        g gVar9 = gVar5.g;
                        gVar9.getClass();
                        gVar5.g(gVar9, i4);
                        if (gVar5.d() != null) {
                            l1.a("Check failed.");
                            return;
                        } else {
                            h.a(gVar5);
                            gVar5 = gVar9;
                        }
                    }
                }
                this.b = gVar5;
                if (gVar5.g == null) {
                    this.a = gVar5;
                }
            }
            aVar.c -= jB;
            this.c += jB;
            j -= jB;
        }
    }

    @Override // kotlinx.io.i
    public final a c() {
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Flushable
    public final void flush() {
    }
}
