package com.airbnb.lottie.compose;

import androidx.compose.runtime.o2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends kotlin.jvm.internal.p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ r c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(r rVar, int i) {
        super(0);
        this.b = i;
        this.c = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.b;
        r rVar = this.c;
        switch (i) {
            case 0:
                return Boolean.valueOf((((com.airbnb.lottie.i) ((o2) rVar.b).getValue()) == null && ((Throwable) ((o2) rVar.c).getValue()) == null) ? false : true);
            case 1:
                return Boolean.valueOf(((Throwable) ((o2) rVar.c).getValue()) != null);
            case 2:
                if (((com.airbnb.lottie.i) ((o2) rVar.b).getValue()) == null && ((Throwable) ((o2) rVar.c).getValue()) == null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                return Boolean.valueOf(((com.airbnb.lottie.i) ((o2) rVar.b).getValue()) != null);
        }
    }
}
