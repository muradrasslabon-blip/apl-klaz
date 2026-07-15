package com.adjust.sdk;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdjustTimeoutCallback b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ Context d;

    public /* synthetic */ w(AdjustTimeoutCallback adjustTimeoutCallback, ArrayList arrayList, Context context, int i) {
        this.a = i;
        this.b = adjustTimeoutCallback;
        this.c = arrayList;
        this.d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.getOnAdidReadListener() != null) {
                    synchronized (this.c) {
                        this.c.remove(this.b);
                        break;
                    }
                    new Handler(this.d.getMainLooper()).post(new v(this, 0));
                    return;
                }
                return;
            default:
                if (this.b.getOnAttributionReadListener() != null) {
                    synchronized (this.c) {
                        this.c.remove(this.b);
                        break;
                    }
                    new Handler(this.d.getMainLooper()).post(new v(this, 1));
                    return;
                }
                return;
        }
    }
}
