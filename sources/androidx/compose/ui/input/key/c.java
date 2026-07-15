package androidx.compose.ui.input.key;

import android.view.KeyEvent;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final long a(int i) {
        long j = ((long) i) << 32;
        int i2 = a.F;
        return j;
    }

    public static final long b(KeyEvent keyEvent) {
        return a(keyEvent.getKeyCode());
    }

    public static final int c(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final Modifier d(Modifier modifier, Function1 function1) {
        return modifier.j0(new d(function1, null));
    }

    public static final Modifier e(Modifier modifier, Function1 function1) {
        return modifier.j0(new d(null, function1));
    }
}
