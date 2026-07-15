package com.facebook.ads.redexgen.core;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C01946y implements InterfaceC0762Tv {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C01946y(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.facebook.ads.redexgen.core.VP
    public final void ACm() {
        WT.A00(new C0757Tq(this));
    }

    @Override // com.facebook.ads.redexgen.core.VP
    public final void ACq() {
        WT.A00(new C0758Tr(this));
    }

    @Override // com.facebook.ads.redexgen.core.VP
    public final void ADp(C0804Vm c0804Vm) {
        WT.A00(new C0760Tt(this, c0804Vm));
    }

    @Override // com.facebook.ads.redexgen.core.VP
    public final void AEl() {
        WT.A00(new C0756Tp(this));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0762Tv
    public final void AEq() {
        WT.A00(new C0759Ts(this));
    }
}
