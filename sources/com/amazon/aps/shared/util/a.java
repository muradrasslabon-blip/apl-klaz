package com.amazon.aps.shared.util;

import com.amazon.aps.shared.util.ApsAsyncUtil;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ApsAsyncUtil.ApsReturnRunnable b;
    public final /* synthetic */ ApsAsyncUtil.ApsExecutionListener c;

    public /* synthetic */ a(ApsAsyncUtil.ApsReturnRunnable apsReturnRunnable, ApsAsyncUtil.ApsExecutionListener apsExecutionListener, int i) {
        this.a = i;
        this.b = apsReturnRunnable;
        this.c = apsExecutionListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ApsAsyncUtil.lambda$runAsyncAndCallback$4(this.b, this.c);
                break;
            case 1:
                ApsAsyncUtil.lambda$runOnUiThreadAndAsyncCallback$1(this.b, this.c);
                break;
            default:
                ApsAsyncUtil.lambda$runAsyncAndCallbackOnUiThread$3(this.b, this.c);
                break;
        }
    }
}
