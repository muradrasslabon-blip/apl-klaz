package com.google.gson.internal.bind;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final b b = new b(Date.class);
    public final Class a;

    public c(Class cls) {
        this.a = cls;
    }

    public final com.google.gson.g0 a(int i, int i2) {
        d dVar = new d(this, i, i2);
        com.google.gson.g0 g0Var = b1.a;
        return new TypeAdapters$29(this.a, dVar);
    }

    public final com.google.gson.g0 b(String str) {
        d dVar = new d(this, str);
        com.google.gson.g0 g0Var = b1.a;
        return new TypeAdapters$29(this.a, dVar);
    }

    public abstract Date c(Date date);
}
