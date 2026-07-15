package com.adyen.checkout.cse.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.bouncycastle.crypto.b {
    public final /* synthetic */ int a = 1;
    public final String b;

    public a(byte[] bArr) {
        kotlin.io.encoding.c.f.getClass();
        this.b = kotlin.io.encoding.c.b(kotlin.io.encoding.c.h, bArr);
    }

    @Override // org.bouncycastle.crypto.b
    public String a() {
        return this.b;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return super.toString();
        }
    }

    public a(String str) {
        this.b = str;
    }
}
