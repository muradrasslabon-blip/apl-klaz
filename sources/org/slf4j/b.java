package org.slf4j;

import okhttp3.internal.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface b {
    boolean a();

    boolean b();

    boolean c();

    boolean d();

    default boolean e(org.slf4j.event.b bVar) {
        int iA = bVar.a();
        if (iA == 0) {
            return d();
        }
        if (iA == 10) {
            return b();
        }
        if (iA == 20) {
            return c();
        }
        if (iA == 30) {
            return a();
        }
        if (iA == 40) {
            return f();
        }
        f.h(bVar, "Level [", "] not recognized.");
        return false;
    }

    boolean f();

    void g(String str, Throwable th);

    String getName();

    void h(String str);

    void i(String str);

    void j(String str);
}
