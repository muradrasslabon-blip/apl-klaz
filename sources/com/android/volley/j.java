package com.android.volley;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final boolean c = k.a;
    public final ArrayList a = new ArrayList();
    public boolean b = false;

    public final synchronized void a(long j, String str) {
        if (this.b) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.a.add(new i(str, j, SystemClock.elapsedRealtime()));
    }

    public final synchronized void b(String str) {
        long j;
        this.b = true;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            j = 0;
        } else {
            j = ((i) arrayList.get(arrayList.size() - 1)).c - ((i) arrayList.get(0)).c;
        }
        if (j <= 0) {
            return;
        }
        long j2 = ((i) this.a.get(0)).c;
        k.a("(%-4d ms) %s", Long.valueOf(j), str);
        for (i iVar : this.a) {
            long j3 = iVar.c;
            k.a("(+%-4d) [%2d] %s", Long.valueOf(j3 - j2), Long.valueOf(iVar.b), iVar.a);
            j2 = j3;
        }
    }

    public final void finalize() {
        if (this.b) {
            return;
        }
        b("Request on the loose");
        k.b("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
