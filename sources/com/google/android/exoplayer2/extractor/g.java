package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import com.adyen.checkout.components.core.Address;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements k {
    public final /* synthetic */ int a;
    public int b;
    public final byte[] c;
    public final long d;
    public long e;
    public int f;
    public Object g;
    public final Object h;

    public g(Uri uri, int i, byte[] bArr, Map map, long j, long j2, int i2) {
        boolean z = true;
        this.a = 1;
        com.google.android.exoplayer2.util.a.f(j >= 0);
        com.google.android.exoplayer2.util.a.f(j >= 0);
        if (j2 <= 0 && j2 != -1) {
            z = false;
        }
        com.google.android.exoplayer2.util.a.f(z);
        this.g = uri;
        this.b = i;
        this.c = (bArr == null || bArr.length == 0) ? null : bArr;
        this.h = Collections.unmodifiableMap(new HashMap(map));
        this.d = j;
        this.e = j2;
        this.f = i2;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void a(int i, int i2, byte[] bArr) {
        c(bArr, i, i2, false);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public int b(int i, int i2, byte[] bArr) throws EOFException, InterruptedIOException {
        g gVar;
        int iMin;
        l(i2);
        int i3 = this.f;
        int i4 = this.b;
        int i5 = i3 - i4;
        if (i5 == 0) {
            gVar = this;
            iMin = gVar.n((byte[]) this.g, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            gVar.f += iMin;
        } else {
            gVar = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy((byte[]) gVar.g, gVar.b, bArr, i, iMin);
        gVar.b += iMin;
        return iMin;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public boolean c(byte[] bArr, int i, int i2, boolean z) {
        if (!h(i2, z)) {
            return false;
        }
        System.arraycopy((byte[]) this.g, this.b - i2, bArr, i, i2);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void e() {
        this.b = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public boolean f(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.f;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy((byte[]) this.g, 0, bArr, i, iMin);
            p(iMin);
        }
        int iN = iMin;
        while (iN < i2 && iN != -1) {
            iN = n(bArr, i, i2, iN, z);
        }
        if (iN != -1) {
            this.e += (long) iN;
        }
        return iN != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long g() {
        return this.e + ((long) this.b);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long getLength() {
        return this.d;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long getPosition() {
        return this.e;
    }

    public boolean h(int i, boolean z) throws EOFException, InterruptedIOException {
        l(i);
        int iN = this.f - this.b;
        while (iN < i) {
            g gVar = this;
            int i2 = i;
            boolean z2 = z;
            iN = gVar.n((byte[]) this.g, this.b, i2, iN, z2);
            if (iN == -1) {
                return false;
            }
            gVar.f = gVar.b + iN;
            this = gVar;
            i = i2;
            z = z2;
        }
        this.b += i;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void i(int i) throws EOFException, InterruptedIOException {
        h(i, false);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void j(int i) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f, i);
        p(iMin);
        int iN = iMin;
        while (iN < i && iN != -1) {
            byte[] bArr = this.c;
            iN = n(bArr, -iN, Math.min(i, bArr.length + iN), iN, false);
        }
        if (iN != -1) {
            this.e += (long) iN;
        }
    }

    public void l(int i) {
        int i2 = this.b + i;
        byte[] bArr = (byte[]) this.g;
        if (i2 > bArr.length) {
            this.g = Arrays.copyOf((byte[]) this.g, com.google.android.exoplayer2.util.v.g(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public int m() throws EOFException, InterruptedIOException {
        g gVar;
        int iMin = Math.min(this.f, 1);
        p(iMin);
        if (iMin == 0) {
            byte[] bArr = this.c;
            gVar = this;
            iMin = gVar.n(bArr, 0, Math.min(1, bArr.length), 0, true);
        } else {
            gVar = this;
        }
        if (iMin != -1) {
            gVar.e += (long) iMin;
        }
        return iMin;
    }

    public int n(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = ((com.google.android.exoplayer2.upstream.f) this.h).read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        okhttp3.internal.f.b();
        return 0;
    }

    public void p(int i) {
        int i2 = this.f - i;
        this.f = i2;
        this.b = 0;
        byte[] bArr = (byte[]) this.g;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.g = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.f
    public int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        g gVar;
        int i3 = this.f;
        int iN = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy((byte[]) this.g, 0, bArr, i, iMin);
            p(iMin);
            iN = iMin;
        }
        if (iN == 0) {
            gVar = this;
            iN = gVar.n(bArr, i, i2, 0, true);
        } else {
            gVar = this;
        }
        if (iN != -1) {
            gVar.e += (long) iN;
        }
        return iN;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        f(bArr, i, i2, false);
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 1:
                int i = this.b;
                if (i == 1) {
                    str = "GET";
                } else if (i == 2) {
                    str = "POST";
                } else {
                    if (i != 3) {
                        com.google.gson.internal.b.r();
                        return null;
                    }
                    str = "HEAD";
                }
                String strValueOf = String.valueOf((Uri) this.g);
                long j = this.e;
                int i2 = this.f;
                StringBuilder sbK = com.adyen.checkout.components.core.internal.data.model.i.k("DataSpec[", str, " ", strValueOf, Address.ADDRESS_NULL_PLACEHOLDER.length() + strValueOf.length() + str.length() + 70);
                androidx.compose.material.c.y(sbK, ", ", this.d, ", ");
                sbK.append(j);
                sbK.append(", null, ");
                sbK.append(i2);
                sbK.append("]");
                return sbK.toString();
            default:
                return super.toString();
        }
    }

    public g(com.google.android.exoplayer2.upstream.f fVar, long j, long j2) {
        this.a = 0;
        this.h = fVar;
        this.e = j;
        this.d = j2;
        this.g = new byte[65536];
        this.c = new byte[4096];
    }
}
