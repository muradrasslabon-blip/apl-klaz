package com.airbnb.lottie.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.p implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ i c;
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(i iVar, int i, int i2) {
        super(1);
        this.b = i2;
        this.c = iVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        int i2 = this.d;
        i iVar = this.c;
        switch (i) {
        }
        return Boolean.valueOf(i.b(iVar, i2, ((Number) obj).longValue()));
    }
}
