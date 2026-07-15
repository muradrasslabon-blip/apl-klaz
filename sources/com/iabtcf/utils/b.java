package com.iabtcf.utils;

import java.util.function.IntPredicate;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements IntPredicate {
    public final /* synthetic */ IntIterable a;

    @Override // java.util.function.IntPredicate
    public final boolean test(int i) {
        return this.a.contains(i);
    }
}
