package io.ktor.client.engine.okhttp;

import io.ktor.http.n;
import java.util.List;
import java.util.Set;
import okhttp3.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements n {
    public final /* synthetic */ s c;

    public i(s sVar) {
        this.c = sVar;
    }

    @Override // io.ktor.util.n
    public final Set a() {
        return this.c.h().entrySet();
    }

    @Override // io.ktor.util.n
    public final boolean b() {
        return true;
    }

    @Override // io.ktor.util.n
    public final List e(String str) {
        str.getClass();
        List listJ = this.c.j(str);
        if (listJ.isEmpty()) {
            return null;
        }
        return listJ;
    }

    @Override // io.ktor.util.n
    public final Set names() {
        return this.c.d();
    }
}
