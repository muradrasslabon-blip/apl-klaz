package kotlinx.datetime.internal.format;

import kotlinx.datetime.format.w0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public abstract r a();

    public abstract Object b();

    public abstract String c();

    public abstract w0 d();

    public final String toString() {
        return "The field " + c() + " (default value is " + b() + ')';
    }
}
