package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class LO {
    public final int A00;
    public final long A01;

    public LO(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public static LO A00(InterfaceC1683ms interfaceC1683ms, C01394v c01394v) throws IOException {
        interfaceC1683ms.AGt(c01394v.A0l(), 0, 8);
        c01394v.A0f(0);
        int iA0C = c01394v.A0C();
        long size = c01394v.A0O();
        return new LO(iA0C, size);
    }
}
