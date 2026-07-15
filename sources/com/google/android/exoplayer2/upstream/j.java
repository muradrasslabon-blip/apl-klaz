package com.google.android.exoplayer2.upstream;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public int d;
    public int e;
    public final boolean a = true;
    public final int b = 65536;
    public int f = 0;
    public a[] g = new a[100];
    public final a[] c = new a[1];

    public final synchronized void a(a[] aVarArr) {
        try {
            int i = this.f;
            int length = aVarArr.length + i;
            a[] aVarArr2 = this.g;
            if (length >= aVarArr2.length) {
                this.g = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i + aVarArr.length));
            }
            for (a aVar : aVarArr) {
                a[] aVarArr3 = this.g;
                int i2 = this.f;
                this.f = i2 + 1;
                aVarArr3[i2] = aVar;
            }
            this.e -= aVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(int i) {
        boolean z = i < this.d;
        this.d = i;
        if (z) {
            c();
        }
    }

    public final synchronized void c() {
        int iMax = Math.max(0, com.google.android.exoplayer2.util.v.e(this.d, this.b) - this.e);
        int i = this.f;
        if (iMax >= i) {
            return;
        }
        Arrays.fill(this.g, iMax, i, (Object) null);
        this.f = iMax;
    }
}
