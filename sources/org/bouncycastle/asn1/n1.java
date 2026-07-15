package org.bouncycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n1 extends InputStream {
    public final InputStream a;
    public final int b;

    public n1(InputStream inputStream, int i) {
        this.a = inputStream;
        this.b = i;
    }

    public final void a() {
        InputStream inputStream = this.a;
        if (inputStream instanceof k1) {
            k1 k1Var = (k1) inputStream;
            k1Var.f = true;
            k1Var.d();
        }
    }
}
