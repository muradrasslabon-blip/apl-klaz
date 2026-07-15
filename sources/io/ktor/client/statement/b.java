package io.ktor.client.statement;

import io.ktor.http.t;
import io.ktor.http.y;
import io.ktor.http.z;
import kotlinx.coroutines.a0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements t, a0 {
    public abstract io.ktor.client.call.e F();

    public abstract io.ktor.utils.io.t b();

    public abstract io.ktor.util.date.d c();

    public abstract io.ktor.util.date.d d();

    public abstract z e();

    public abstract y f();

    public final String toString() {
        return "HttpResponse[" + F().c().getUrl() + ", " + e() + ']';
    }
}
