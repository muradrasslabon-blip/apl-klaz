package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0n, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C0n extends C0q {
    @Override // com.facebook.ads.redexgen.core.C0648Pg
    public final C0663Py A07(View view, C0663Py c0663Py) {
        WindowInsets result = (WindowInsets) C0663Py.A01(c0663Py);
        WindowInsets unwrapped = view.dispatchApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C0663Py.A00(result);
    }

    @Override // com.facebook.ads.redexgen.core.C0648Pg
    public final C0663Py A08(View view, C0663Py c0663Py) {
        WindowInsets result = (WindowInsets) C0663Py.A01(c0663Py);
        WindowInsets unwrapped = view.onApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C0663Py.A00(result);
    }

    @Override // com.facebook.ads.redexgen.core.C0648Pg
    public final void A0A(View view) {
        view.stopNestedScroll();
    }

    @Override // com.facebook.ads.redexgen.core.C0648Pg
    public final void A0E(View view, PR pr) {
        if (pr == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0647Pf(this, pr));
        }
    }
}
