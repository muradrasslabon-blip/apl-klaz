package com.google.android.exoplayer2.util;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class t {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public t(Handler handler) {
        this.a = handler;
    }

    public static s b() {
        s sVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                sVar = arrayList.isEmpty() ? new s() : (s) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }

    public final s a(int i, Object obj) {
        s sVarB = b();
        sVarB.a = this.a.obtainMessage(i, obj);
        return sVarB;
    }

    public final void c(int i) {
        this.a.sendEmptyMessage(i);
    }
}
