package com.microsoft.clarity.observers;

import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ f c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(f fVar, int i) {
        super(1);
        this.b = i;
        this.c = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        c0 c0Var = c0.a;
        f fVar = this.c;
        switch (i) {
            case 0:
                Exception exc = (Exception) obj;
                exc.getClass();
                fVar.a(exc, com.microsoft.clarity.models.telemetry.d.ActivityLifecycle);
                break;
            case 1:
                Exception exc2 = (Exception) obj;
                exc2.getClass();
                fVar.a(exc2, com.microsoft.clarity.models.telemetry.d.ActivityLifecycle);
                break;
            default:
                Exception exc3 = (Exception) obj;
                exc3.getClass();
                fVar.a(exc3, com.microsoft.clarity.models.telemetry.d.ActivityLifecycle);
                break;
        }
        return c0Var;
    }
}
