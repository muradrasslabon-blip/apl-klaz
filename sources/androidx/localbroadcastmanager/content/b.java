package androidx.localbroadcastmanager.content;

import android.content.Context;
import androidx.appcompat.app.g;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final Object f = new Object();
    public static b g;
    public final Context a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ArrayList d = new ArrayList();
    public final g e;

    public b(Context context) {
        this.a = context;
        this.e = new g(this, context.getMainLooper(), 1);
    }

    public static b a(Context context) {
        b bVar;
        synchronized (f) {
            try {
                if (g == null) {
                    g = new b(context.getApplicationContext());
                }
                bVar = g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }
}
