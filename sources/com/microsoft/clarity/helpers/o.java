package com.microsoft.clarity.helpers;

import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.p implements Function1 {
    public static final o c;
    public static final o d;
    public static final o e;
    public static final o f;
    public final /* synthetic */ int b;

    static {
        int i = 1;
        c = new o(i, 0);
        d = new o(i, 1);
        e = new o(i, 2);
        f = new o(i, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        kotlin.c0 c0Var = kotlin.c0.a;
        switch (i) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                break;
            case 1:
                WeakReference weakReference2 = (WeakReference) obj;
                weakReference2.getClass();
                break;
            case 2:
                Exception exc = (Exception) obj;
                exc.getClass();
                com.microsoft.clarity.utils.g.e(exc);
                break;
            default:
                Exception exc2 = (Exception) obj;
                exc2.getClass();
                com.microsoft.clarity.utils.g.e(exc2);
                break;
        }
        return c0Var;
    }
}
