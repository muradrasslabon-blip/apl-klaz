package com.braze.storage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ b4(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$11$lambda$10(str);
            case 1:
                return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$4$lambda$2(str);
            case 2:
                return a0.a(str);
            case 3:
                return b2.f(str);
            case 4:
                return b2.d(str);
            case 5:
                return b2.e(str);
            case 6:
                return b2.a(str);
            case 7:
                return b2.b(str);
            case 8:
                return b2.c(str);
            case 9:
                return c1.a(str);
            case 10:
                return c1.b(str);
            case 11:
                return f0.a(str);
            case 12:
                return i3.a(str, "41.1.1");
            case 13:
                return j.a(str);
            case 14:
                return m1.a(str);
            case 15:
                return n0.a(str);
            case 16:
                return p.e(str);
            case 17:
                return p.g(str);
            case 18:
                return p.h(str);
            case 19:
                return p.k(str);
            case 20:
                return p.l(str);
            case 21:
                return p.m(str);
            case 22:
                return p.c(str);
            case 23:
                return p.j(str);
            case 24:
                return p.d(str);
            case 25:
                return p.o(str);
            case 26:
                return p.p(str);
            case 27:
                return p.n(str);
            case 28:
                return r.a(str);
            default:
                return s.a(str);
        }
    }
}
