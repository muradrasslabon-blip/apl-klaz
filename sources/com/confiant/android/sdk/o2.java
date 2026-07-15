package com.confiant.android.sdk;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o2 {
    public final n2 a;
    public final String b;
    public final Field c;
    public final n2 d;

    public o2(n2 n2Var, String str, Field field, n2 n2Var2) {
        this.a = n2Var;
        this.b = str;
        this.c = field;
        this.d = n2Var2;
    }

    public final String a() {
        String string = this.c.toString();
        string.getClass();
        return this.b + "<" + string + "> <" + this.a.b() + ">";
    }
}
