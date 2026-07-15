package com.braze.support;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements Function0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ j0 b;
    public final /* synthetic */ String c;

    public /* synthetic */ v(String str, j0 j0Var) {
        this.c = str;
        this.b = j0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.c;
        j0 j0Var = this.b;
        switch (i) {
            case 0:
                return ReflectionUtils.getDeclaredMethodQuietly$lambda$2(str, j0Var);
            default:
                return com.braze.triggers.managers.a.a(j0Var, str);
        }
    }

    public /* synthetic */ v(j0 j0Var, String str) {
        this.b = j0Var;
        this.c = str;
    }
}
