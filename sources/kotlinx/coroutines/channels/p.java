package kotlinx.coroutines.channels;

import com.braze.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p {
    public static final o b = new o();
    public final Object a;

    public static final Object a(Object obj) {
        if (obj instanceof o) {
            return null;
        }
        return obj;
    }

    public static final void b(Object obj) {
        if (obj instanceof o) {
            if (!(obj instanceof n)) {
                l1.a("Trying to call 'getOrThrow' on a failed result of a non-closed channel");
                return;
            }
            Throwable th = ((n) obj).a;
            if (th != null) {
                throw th;
            }
            l1.a("Trying to call 'getOrThrow' on a channel closed without a cause");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return kotlin.jvm.internal.n.d(this.a, ((p) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof n) {
            return ((n) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
