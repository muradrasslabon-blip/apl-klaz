package com.google.android.play.core.appupdate;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final int a;
    public final PendingIntent b;
    public final PendingIntent c;
    public boolean d = false;

    public a(int i, long j, long j2, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4) {
        this.a = i;
        this.b = pendingIntent;
        this.c = pendingIntent2;
    }

    public final PendingIntent a(l lVar) {
        PendingIntent pendingIntent;
        int i = lVar.a;
        if (i == 0) {
            PendingIntent pendingIntent2 = this.c;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            return null;
        }
        if (i != 1 || (pendingIntent = this.b) == null) {
            return null;
        }
        return pendingIntent;
    }
}
