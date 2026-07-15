package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends b {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(byte[] bArr, int i) {
        super(bArr, i);
        this.d = 0;
    }

    @Override // org.bouncycastle.asn1.r
    public final void j(q qVar, boolean z) throws IOException {
        int i = this.d;
        byte[] bArr = this.a;
        switch (i) {
            case 0:
                int i2 = bArr[0] & 255;
                int length = bArr.length;
                int i3 = length - 1;
                byte b = bArr[i3];
                byte b2 = (byte) ((255 << i2) & b);
                if (b != b2) {
                    qVar.p(3, z);
                    qVar.k(length);
                    qVar.j(bArr, 0, i3);
                    qVar.i(b2);
                } else {
                    qVar.m(bArr, 3, z);
                }
                break;
            default:
                qVar.m(bArr, 3, z);
                break;
        }
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean k() {
        switch (this.d) {
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final int l(boolean z) {
        switch (this.d) {
        }
        return q.g(this.a.length, z);
    }

    @Override // org.bouncycastle.asn1.b, org.bouncycastle.asn1.r
    public r o() {
        switch (this.d) {
            case 0:
                return this;
            default:
                return super.o();
        }
    }

    @Override // org.bouncycastle.asn1.b, org.bouncycastle.asn1.r
    public final r p() {
        int i = this.d;
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(byte[] bArr, int i, byte b) {
        super(bArr);
        this.d = i;
    }
}
