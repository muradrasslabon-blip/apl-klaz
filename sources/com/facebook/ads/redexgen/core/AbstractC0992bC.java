package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC0992bC {
    public static void A00(View view, boolean z, View.OnClickListener onClickListener) {
        if (!z) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z) {
                return;
            }
            ViewOnClickListenerC0991bB viewOnClickListenerC0991bB = new ViewOnClickListenerC0991bB(onClickListener);
            view.setOnClickListener(viewOnClickListenerC0991bB);
            view.setOnTouchListener(new ViewOnTouchListenerC0990bA(viewOnClickListenerC0991bB));
        }
    }
}
