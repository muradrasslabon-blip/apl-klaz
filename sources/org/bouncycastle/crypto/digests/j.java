package org.bouncycastle.crypto.digests;

import androidx.appcompat.app.s;
import kotlinx.datetime.internal.format.l;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i) {
        super(i, org.bouncycastle.crypto.c.ANY);
        if (i == 128 || i == 256) {
        } else {
            com.google.gson.internal.b.n(s.m(i, "'bitStrength' ", " not supported for SHAKE"));
            throw null;
        }
    }

    @Override // org.bouncycastle.crypto.h
    public final String b() {
        return "SHAKE" + this.e;
    }

    @Override // org.bouncycastle.crypto.digests.b, org.bouncycastle.crypto.h
    public final int c() {
        return this.e / 4;
    }

    @Override // org.bouncycastle.crypto.h
    public final int d(int i, byte[] bArr) {
        int i2 = this.e / 4;
        l(i, i2, bArr);
        return i2;
    }

    @Override // org.bouncycastle.crypto.digests.b
    public final org.bouncycastle.crypto.b i() {
        return new l(b());
    }

    public final void l(int i, int i2, byte[] bArr) {
        m(i, i2, bArr);
        reset();
    }

    public final void m(int i, int i2, byte[] bArr) {
        if (!this.f) {
            h(15, 4);
        }
        k(i, ((long) i2) * 8, bArr);
    }
}
