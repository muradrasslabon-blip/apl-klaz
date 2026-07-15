package com.microsoft.clarity.managers;

import android.app.Activity;
import android.content.Context;
import com.microsoft.clarity.helpers.f0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.microsoft.clarity.observers.callbacks.b {
    public final e a;
    public final j b;
    public final f0 c;

    public g(Context context, e eVar, j jVar, f0 f0Var, com.microsoft.clarity.observers.f fVar) {
        context.getClass();
        f0Var.getClass();
        this.a = eVar;
        this.b = jVar;
        this.c = f0Var;
        fVar.b(this);
        f fVar2 = new f(this);
        com.microsoft.clarity.utils.g.b("Register a callback.");
        eVar.k.add(fVar2);
    }

    @Override // com.microsoft.clarity.observers.callbacks.a
    public final void a(Exception exc, com.microsoft.clarity.models.telemetry.d dVar) {
        exc.getClass();
        dVar.getClass();
    }

    @Override // com.microsoft.clarity.observers.callbacks.b
    public final void onActivityPaused(Activity activity) {
        this.c.a();
    }

    @Override // com.microsoft.clarity.observers.callbacks.b
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // com.microsoft.clarity.observers.callbacks.b
    public final void onActivityResumed(Activity activity) {
    }
}
