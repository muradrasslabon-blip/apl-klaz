package com.facebook.ads.redexgen.core;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class A7 extends AbstractC1777oQ {
    public int[] A00;
    public int[] A01;

    @Override // com.facebook.ads.redexgen.core.AbstractC1777oQ
    public final C01003i A09(C01003i c01003i) throws C01013j {
        int[] iArr = this.A01;
        if (iArr == null) {
            return C01003i.A05;
        }
        if (c01003i.A02 == 2) {
            int i = c01003i.A01 != iArr.length ? 1 : 0;
            int i2 = 0;
            while (i2 < iArr.length) {
                int i3 = iArr[i2];
                if (i3 < c01003i.A01) {
                    i |= i3 != i2 ? 1 : 0;
                    i2++;
                } else {
                    throw new C01013j(c01003i);
                }
            }
            if (i != 0) {
                return new C01003i(c01003i.A03, iArr.length, 2);
            }
            return C01003i.A05;
        }
        throw new C01013j(c01003i);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC1777oQ
    public final void A0A() {
        this.A00 = this.A01;
    }

    public final void A0C(int[] iArr) {
        this.A01 = iArr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01023k
    public final void AHH(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) AbstractC01163y.A01(this.A00);
        int iPosition = byteBuffer.position();
        int outputSize = byteBuffer.limit();
        int position = outputSize - iPosition;
        ByteBuffer byteBufferA00 = A00(this.A06.A00 * (position / this.A05.A00));
        while (iPosition < outputSize) {
            for (int i : iArr) {
                byteBufferA00.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.A05.A00;
        }
        byteBuffer.position(outputSize);
        byteBufferA00.flip();
    }
}
