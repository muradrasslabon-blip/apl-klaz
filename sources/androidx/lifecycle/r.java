package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static t a(Lifecycle.State state) {
        state.getClass();
        int i = q.a[state.ordinal()];
        if (i == 1) {
            return t.ON_DESTROY;
        }
        if (i == 2) {
            return t.ON_STOP;
        }
        if (i != 3) {
            return null;
        }
        return t.ON_PAUSE;
    }

    public static t b(Lifecycle.State state) {
        state.getClass();
        int i = q.a[state.ordinal()];
        if (i == 1) {
            return t.ON_START;
        }
        if (i == 2) {
            return t.ON_RESUME;
        }
        if (i != 5) {
            return null;
        }
        return t.ON_CREATE;
    }

    public static t c(Lifecycle.State state) {
        state.getClass();
        int i = q.a[state.ordinal()];
        if (i == 1) {
            return t.ON_CREATE;
        }
        if (i == 2) {
            return t.ON_START;
        }
        if (i != 3) {
            return null;
        }
        return t.ON_RESUME;
    }
}
