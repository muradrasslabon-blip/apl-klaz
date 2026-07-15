package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends n1 {
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public k1(InputStream inputStream, int i) throws IOException {
        super(inputStream, i);
        this.e = false;
        this.f = true;
        this.c = inputStream.read();
        int i2 = inputStream.read();
        this.d = i2;
        if (i2 >= 0) {
            d();
        } else {
            okhttp3.internal.f.b();
            throw null;
        }
    }

    public final boolean d() {
        if (!this.e && this.f && this.c == 0 && this.d == 0) {
            this.e = true;
            a();
        }
        return this.e;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f || i2 < 3) {
            return super.read(bArr, i, i2);
        }
        if (this.e) {
            return -1;
        }
        InputStream inputStream = this.a;
        int i3 = inputStream.read(bArr, i + 2, i2 - 2);
        if (i3 < 0) {
            okhttp3.internal.f.b();
            return 0;
        }
        bArr[i] = (byte) this.c;
        bArr[i + 1] = (byte) this.d;
        this.c = inputStream.read();
        int i4 = inputStream.read();
        this.d = i4;
        if (i4 >= 0) {
            return i3 + 2;
        }
        okhttp3.internal.f.b();
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (d()) {
            return -1;
        }
        int i = this.a.read();
        if (i < 0) {
            okhttp3.internal.f.b();
            return 0;
        }
        int i2 = this.c;
        this.c = this.d;
        this.d = i;
        return i2;
    }
}
