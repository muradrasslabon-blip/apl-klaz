package com.tapadoo.alerter;

import android.content.Context;
import android.os.Build;
import android.view.WindowManager;
import com.braze.models.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p implements Function0 {
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(0);
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.b;
        if (i >= 30) {
            return context.getDisplay();
        }
        Object systemService = context.getApplicationContext().getSystemService("window");
        if (systemService != null) {
            return ((WindowManager) systemService).getDefaultDisplay();
        }
        r.c("null cannot be cast to non-null type android.view.WindowManager");
        return null;
    }
}
