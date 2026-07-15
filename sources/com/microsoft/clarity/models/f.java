package com.microsoft.clarity.models;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p implements Function1 {
    public static final f c;
    public static final f d;
    public static final f e;
    public static final f f;
    public final /* synthetic */ int b;

    static {
        int i = 1;
        c = new f(i, 0);
        d = new f(i, 1);
        e = new f(i, 2);
        f = new f(i, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
        }
        return String.valueOf(obj);
    }
}
