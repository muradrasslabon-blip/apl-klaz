package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.i9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1418i9 implements InterfaceC0636Ou {
    private C0637Ov A00(InterfaceC0635Ot interfaceC0635Ot) {
        return (C0637Ov) interfaceC0635Ot.A7E();
    }

    public final void A01(InterfaceC0635Ot interfaceC0635Ot) {
        if (!interfaceC0635Ot.A9R()) {
            interfaceC0635Ot.AJl(0, 0, 0, 0);
            return;
        }
        float fA8S = A8S(interfaceC0635Ot);
        float fA8r = A8r(interfaceC0635Ot);
        float elevation = AbstractC0639Ox.A00(fA8S, fA8r, interfaceC0635Ot.A8q());
        int vPadding = (int) Math.ceil(elevation);
        float elevation2 = AbstractC0639Ox.A01(fA8S, fA8r, interfaceC0635Ot.A8q());
        int iCeil = (int) Math.ceil(elevation2);
        interfaceC0635Ot.AJl(vPadding, iCeil, vPadding, iCeil);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final ColorStateList A71(InterfaceC0635Ot interfaceC0635Ot) {
        return A00(interfaceC0635Ot).A05();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final float A7v(InterfaceC0635Ot interfaceC0635Ot) {
        return interfaceC0635Ot.A7F().getElevation();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final float A8S(InterfaceC0635Ot interfaceC0635Ot) {
        return A00(interfaceC0635Ot).A03();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final float A8X(InterfaceC0635Ot interfaceC0635Ot) {
        return A8r(interfaceC0635Ot) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final float A8Y(InterfaceC0635Ot interfaceC0635Ot) {
        return A8r(interfaceC0635Ot) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final float A8r(InterfaceC0635Ot interfaceC0635Ot) {
        return A00(interfaceC0635Ot).A04();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final void AAE() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final void AAG(InterfaceC0635Ot interfaceC0635Ot, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        C0637Ov background = new C0637Ov(colorStateList, f);
        interfaceC0635Ot.AJK(background);
        View view = interfaceC0635Ot.A7F();
        view.setClipToOutline(true);
        view.setElevation(f2);
        AJX(interfaceC0635Ot, f3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final void ADP(InterfaceC0635Ot interfaceC0635Ot) {
        AJX(interfaceC0635Ot, A8S(interfaceC0635Ot));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final void AFT(InterfaceC0635Ot interfaceC0635Ot) {
        AJX(interfaceC0635Ot, A8S(interfaceC0635Ot));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final void AJJ(InterfaceC0635Ot interfaceC0635Ot, ColorStateList colorStateList) {
        A00(interfaceC0635Ot).A08(colorStateList);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final void AJP(InterfaceC0635Ot interfaceC0635Ot, float f) {
        interfaceC0635Ot.A7F().setElevation(f);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final void AJX(InterfaceC0635Ot interfaceC0635Ot, float f) {
        A00(interfaceC0635Ot).A07(f, interfaceC0635Ot.A9R(), interfaceC0635Ot.A8q());
        A01(interfaceC0635Ot);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0636Ou
    public final void AJj(InterfaceC0635Ot interfaceC0635Ot, float f) {
        A00(interfaceC0635Ot).A06(f);
    }
}
