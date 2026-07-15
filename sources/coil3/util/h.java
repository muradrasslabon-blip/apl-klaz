package coil3.util;

import android.os.SystemClock;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements c {
    @Override // coil3.util.c
    public final boolean b(coil3.size.h hVar) {
        coil3.size.c cVar = hVar.a;
        boolean z = cVar instanceof coil3.size.a;
        int i = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        if ((z ? ((coil3.size.a) cVar).a : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        coil3.size.c cVar2 = hVar.b;
        if (cVar2 instanceof coil3.size.a) {
            i = ((coil3.size.a) cVar2).a;
        }
        return i > 100;
    }

    @Override // coil3.util.c
    public final boolean f() {
        boolean z;
        synchronized (b.a) {
            try {
                int i = b.c;
                b.c = i + 1;
                if (i >= 30 || SystemClock.uptimeMillis() > b.d + 30000) {
                    b.c = 0;
                    b.d = SystemClock.uptimeMillis();
                    String[] list = b.b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    b.e = list.length < 800;
                }
                z = b.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
