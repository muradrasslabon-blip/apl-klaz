package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C0272Ao implements SharedViewpointManager {
    public static boolean A07;
    public static byte[] A08;
    public InterfaceC1948rY A00;
    public InterfaceC1936rI A01;
    public C1924r5 A02;
    public final InterfaceC1937rJ A04;
    public final ViewpointQeConfig A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC1936rI A03 = new C0273Ap(this);

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-28};
    }

    static {
        A04();
        A07 = false;
    }

    public C0272Ao(ViewpointQeConfig viewpointQeConfig, InterfaceC1948rY interfaceC1948rY, InterfaceC1937rJ interfaceC1937rJ) {
        this.A05 = viewpointQeConfig;
        this.A00 = interfaceC1948rY;
        this.A04 = interfaceC1937rJ;
    }

    public static C0272Ao A01() {
        return new C0272Ao(new ViewpointQeConfig(), new C0275Ar(), null);
    }

    private void A05(AbstractC1939rL abstractC1939rL, InterfaceC1944rQ interfaceC1944rQ, InterfaceC0270Al interfaceC0270Al, ViewpointAutoOcclusion viewpointAutoOcclusion) {
        this.A02 = C1924r5.A01(this.A05, abstractC1939rL, interfaceC1944rQ, interfaceC0270Al, viewpointAutoOcclusion);
        if (0 != 0) {
            this.A02.A04(null);
        }
        this.A02.A05(this.A03);
    }

    private void A06(DspViewableNode dspViewableNode, C1945rU c1945rU) {
        C1924r5 c1924r5 = this.A02;
        if (c1924r5 != null && dspViewableNode != null) {
            if (this.A05.A00 && c1945rU != null) {
                c1924r5.A07(dspViewableNode, c1945rU);
            } else {
                c1924r5.A06(dspViewableNode);
            }
        }
    }

    private void A07(DspViewableNode dspViewableNode, C1945rU c1945rU, C1941rN c1941rN) {
        C1924r5 c1924r5 = this.A02;
        if (c1924r5 != null && dspViewableNode != null && c1941rN != null) {
            if (this.A05.A00 && c1945rU != null) {
                c1941rN.A02 = dspViewableNode.hashCode() + A02(0, 1, 27) + c1941rN.A08 + c1945rU;
                c1924r5.A08(dspViewableNode, c1945rU, c1941rN);
            } else {
                c1924r5.A09(dspViewableNode, c1941rN);
            }
        }
    }

    public final void A08(View view) {
        A06(view != null ? ViewpointViewNode.A00(view) : null, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.rN != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public final void A09(View view, C1941rN<?, ?> c1941rN) {
        A07(view != null ? ViewpointViewNode.A00(view) : null, null, c1941rN);
    }

    public final void A0A(AbstractC1939rL abstractC1939rL, View view) {
        if (abstractC1939rL != null && view != null) {
            A05(abstractC1939rL, new C0274Aq(view, this.A00), new C00641u(null), null);
        }
    }
}
