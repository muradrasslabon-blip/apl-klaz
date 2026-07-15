package com.facebook.ads.redexgen.core;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC1777oQ implements InterfaceC01023k {
    public boolean A04;
    public ByteBuffer A02 = InterfaceC01023k.A00;
    public ByteBuffer A03 = InterfaceC01023k.A00;
    public C01003i A00 = C01003i.A05;
    public C01003i A01 = C01003i.A05;
    public C01003i A05 = C01003i.A05;
    public C01003i A06 = C01003i.A05;

    public abstract C01003i A09(C01003i c01003i) throws C01013j;

    public final ByteBuffer A00(int i) {
        if (this.A02.capacity() < i) {
            this.A02 = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.A02.clear();
        }
        this.A03 = this.A02;
        return this.A02;
    }

    public final boolean A01() {
        return this.A03.hasRemaining();
    }

    public void A0A() {
    }

    public void A0B() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01023k
    public final C01003i A57(C01003i c01003i) throws C01013j {
        this.A00 = c01003i;
        this.A01 = A09(c01003i);
        return AAL() ? this.A01 : C01003i.A05;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01023k
    public ByteBuffer A8d() {
        ByteBuffer byteBuffer = this.A03;
        ByteBuffer outputBuffer = InterfaceC01023k.A00;
        this.A03 = outputBuffer;
        return byteBuffer;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01023k
    public boolean AAL() {
        return this.A01 != C01003i.A05;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01023k
    public boolean AAP() {
        return this.A04 && this.A03 == InterfaceC01023k.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01023k
    public final void AHG() {
        this.A04 = true;
        A0B();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC01023k
    public final void flush() {
        this.A03 = InterfaceC01023k.A00;
        this.A04 = false;
        this.A05 = this.A00;
        this.A06 = this.A01;
        A0A();
    }
}
