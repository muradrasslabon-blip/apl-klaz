package com.mikepenz.fastadapter.utils;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p implements Function1 {
    public static final b b = new b(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.mikepenz.fastadapter.items.a aVar = (com.mikepenz.fastadapter.items.a) obj;
        aVar.getClass();
        return aVar;
    }
}
