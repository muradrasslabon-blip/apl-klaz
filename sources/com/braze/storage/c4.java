package com.braze.storage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.datastore.preferences.core.d b;

    public /* synthetic */ c4(androidx.datastore.preferences.core.d dVar, int i) {
        this.a = i;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        androidx.datastore.preferences.core.d dVar = this.b;
        switch (i) {
            case 0:
                return a0.a(dVar);
            case 1:
                return f0.a(dVar);
            default:
                return u.a(dVar);
        }
    }
}
