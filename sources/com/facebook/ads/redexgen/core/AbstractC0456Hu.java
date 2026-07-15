package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC0456Hu {
    public final InterfaceC0439Hd A00;

    public abstract boolean A0B(C01394v c01394v) throws C3K;

    public abstract boolean A0C(C01394v c01394v, long j) throws C3K;

    public AbstractC0456Hu(InterfaceC0439Hd interfaceC0439Hd) {
        this.A00 = interfaceC0439Hd;
    }

    public final boolean A00(C01394v c01394v, long j) throws C3K {
        return A0B(c01394v) && A0C(c01394v, j);
    }
}
