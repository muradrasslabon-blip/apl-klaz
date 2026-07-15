package com.kameleoon.utils;

import android.content.Context;
import androidx.lifecycle.b0;
import androidx.lifecycle.o0;
import androidx.lifecycle.t;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements b0 {
    public static final b d = new b();
    public final ArrayList a = new ArrayList();
    public androidx.work.impl.constraints.d b;
    public Context c;

    @o0(t.ON_STOP)
    private void onAppBackgrounded() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((c) it.next()).f();
        }
    }

    @o0(t.ON_START)
    private void onAppForegrounded() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a();
        }
    }
}
