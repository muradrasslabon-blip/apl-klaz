package com.tapadoo.alerter;

import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i) {
        this.a = i;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        e eVar = this.b;
        switch (i) {
            case 0:
                try {
                    if (eVar.getParent() != null) {
                        try {
                            ViewParent parent = eVar.getParent();
                            if (parent == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                            }
                            ((ViewGroup) parent).removeView(eVar);
                            eVar.getOnHideListener$alerter_release();
                            return;
                        } catch (Exception unused) {
                            Log.e(d.class.getSimpleName(), "Cannot remove from parent layout");
                            return;
                        }
                    }
                    return;
                } catch (Exception e) {
                    Log.e(d.class.getSimpleName(), Log.getStackTraceString(e));
                    return;
                }
            case 1:
                eVar.e();
                return;
            default:
                ViewParent parent2 = eVar.getParent();
                if (!(parent2 instanceof ViewGroup)) {
                    parent2 = null;
                }
                ViewGroup viewGroup = (ViewGroup) parent2;
                if (viewGroup != null) {
                    viewGroup.removeView(eVar);
                    return;
                }
                return;
        }
    }
}
