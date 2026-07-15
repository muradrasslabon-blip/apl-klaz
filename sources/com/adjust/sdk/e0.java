package com.adjust.sdk;

import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import tSRLqt.h1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements Runnable {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e0(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ActivityHandler) this.c).setAskingAttributionI(this.b);
                break;
            case 1:
                ((h1) this.c).m = this.b;
                break;
            case 2:
                this.b = false;
                int i = AspectRatioFrameLayout.d;
                break;
            default:
                super/*androidx.swiperefreshlayout.widget.SwipeRefreshLayout*/.setRefreshing(this.b);
                break;
        }
    }

    public e0(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.a = 2;
        this.c = aspectRatioFrameLayout;
    }
}
