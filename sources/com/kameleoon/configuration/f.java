package com.kameleoon.configuration;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final e[] a;

    public f(Collection collection) {
        e[] eVarArr = (e[]) collection.toArray(new e[0]);
        this.a = eVarArr;
        Arrays.sort(eVarArr, new androidx.browser.trusted.c(25));
    }
}
