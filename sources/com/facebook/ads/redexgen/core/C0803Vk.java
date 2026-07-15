package com.facebook.ads.redexgen.core;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C0803Vk {
    public final InterfaceC0801Vi A0B;
    public final boolean A0F;
    public final String A0C = C0803Vk.class.getSimpleName();
    public final int A07 = FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
    public final int A0A = 102;
    public final int A08 = FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
    public final int A03 = 104;
    public final int A09 = 105;
    public final int A02 = FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE;
    public final int A04 = FacebookMediationAdapter.ERROR_NULL_CONTEXT;
    public final int A05 = FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS;
    public final int A06 = FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
    public final int A01 = FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD;
    public final boolean A0E = false;
    public long A00 = -1;
    public final List<C0802Vj> A0D = new LinkedList();

    public C0803Vk(T8 t8, InterfaceC0801Vi interfaceC0801Vi) {
        int nativeViewabilityHistorySamplingRate = AbstractC0784Ur.A0D(t8);
        if (nativeViewabilityHistorySamplingRate < 1) {
            this.A0F = false;
        } else {
            this.A0F = t8.A09().A00() < 1.0d / ((double) nativeViewabilityHistorySamplingRate);
        }
        this.A0B = interfaceC0801Vi;
    }

    private int A00() {
        return this.A0B.A7d();
    }

    private int A01() {
        if (this.A00 > 0) {
            return (int) (System.currentTimeMillis() - this.A00);
        }
        return -1;
    }

    private void A03(C0802Vj c0802Vj) {
        synchronized (this.A0D) {
            this.A0D.add(c0802Vj);
        }
    }

    public final void A04() {
        if (!this.A0F) {
            return;
        }
        A03(new C0802Vj(A01(), FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD, A00(), null));
    }

    public final void A05() {
        if (!this.A0F) {
            return;
        }
        A03(new C0802Vj(A01(), FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE, A00(), null));
    }

    public final void A06() {
        if (!this.A0F) {
            return;
        }
        A03(new C0802Vj(A01(), 104, A00(), null));
    }

    public final void A07() {
        if (!this.A0F) {
            return;
        }
        A03(new C0802Vj(A01(), FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD, -1, null));
    }

    public final void A08() {
        if (!this.A0F) {
            return;
        }
        A03(new C0802Vj(A01(), FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, A00(), null));
    }

    public final void A09() {
        if (!this.A0F) {
            return;
        }
        this.A00 = System.currentTimeMillis();
        A03(new C0802Vj(0, FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, -1, null));
    }

    public final void A0A() {
        if (!this.A0F) {
            return;
        }
        A03(new C0802Vj(A01(), 105, A00(), null));
    }

    public final void A0B() {
        if (!this.A0F) {
            return;
        }
        A03(new C0802Vj(A01(), 102, A00(), null));
    }

    public final void A0C(T8 t8, String str) {
        if (!this.A0F) {
            return;
        }
        A03(new C0802Vj(A01(), FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT, A00(), null));
        YG.A06.execute(new RunnableC0800Vh(this, str, t8));
    }
}
