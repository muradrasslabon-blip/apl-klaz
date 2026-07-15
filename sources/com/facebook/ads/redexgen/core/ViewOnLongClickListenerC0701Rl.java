package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class ViewOnLongClickListenerC0701Rl implements View.OnLongClickListener {
    public final /* synthetic */ C1372hM A00;
    public final /* synthetic */ C0986b6 A01;

    public ViewOnLongClickListenerC0701Rl(C1372hM c1372hM, C0986b6 c0986b6) {
        this.A00 = c1372hM;
        this.A01 = c0986b6;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.A00.A00 != null) {
            this.A01.setBounds(0, 0, this.A00.A00.getWidth(), this.A00.A00.getHeight());
            this.A01.A0D(!this.A01.A0E());
        }
        return true;
    }
}
