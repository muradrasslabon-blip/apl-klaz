package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public final AudioManager a;
    public final b b;
    public e1 c;
    public int d;
    public float e = 1.0f;

    public c(Context context, Handler handler, e1 e1Var) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.a = audioManager;
        this.c = e1Var;
        this.b = new b(this, handler);
        this.d = 0;
    }

    public final void a() {
        if (this.d == 0) {
            return;
        }
        if (com.google.android.exoplayer2.util.v.a < 26) {
            this.a.abandonAudioFocus(this.b);
        }
        b(0);
    }

    public final void b(int i) {
        if (this.d == i) {
            return;
        }
        this.d = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.e == f) {
            return;
        }
        this.e = f;
        e1 e1Var = this.c;
        if (e1Var != null) {
            g1 g1Var = e1Var.a;
            g1Var.P0(1, 2, Float.valueOf(g1Var.D * g1Var.o.e));
        }
    }

    public final int c(int i, boolean z) {
        a();
        return z ? 1 : -1;
    }
}
