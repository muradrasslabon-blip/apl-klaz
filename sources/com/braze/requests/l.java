package com.braze.requests;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;
    public final /* synthetic */ List c;

    public /* synthetic */ l(e eVar, ArrayList arrayList, int i) {
        this.a = i;
        this.b = eVar;
        this.c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        List list = this.c;
        e eVar = this.b;
        switch (i) {
            case 0:
                return e.b(eVar, list);
            default:
                return e.a(eVar, list);
        }
    }
}
