package com.google.firebase.perf.util;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.b1;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.i2;
import kotlinx.coroutines.channels.u;
import kotlinx.coroutines.channels.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(d dVar, View view) {
        this.a = 0;
        this.c = dVar;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.a;
        Object obj = this.c;
        View view = this.b;
        switch (i) {
            case 0:
                view.getViewTreeObserver().removeOnDrawListener((d) obj);
                break;
            case 1:
                b1 b1Var = (b1) obj;
                WindowInsetsCompat windowInsetsCompatZ = ViewCompat.z(view);
                if (windowInsetsCompatZ != null && windowInsetsCompatZ.s(i2.c())) {
                    z = true;
                }
                b1Var.setValue(Boolean.valueOf(z));
                break;
            default:
                v vVar = (v) obj;
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                ((u) vVar).c(Boolean.valueOf(view.getRootView().getHeight() - rect.height() > 300));
                break;
        }
    }

    public /* synthetic */ c(View view, Object obj, int i) {
        this.a = i;
        this.b = view;
        this.c = obj;
    }
}
