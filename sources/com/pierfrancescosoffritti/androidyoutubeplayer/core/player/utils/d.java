package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.e;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.a {
    public boolean a;
    public boolean b;
    public com.pierfrancescosoffritti.androidyoutubeplayer.core.player.c c;
    public String d;
    public float e;

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.a
    public final void a(e eVar, float f) {
        eVar.getClass();
        this.e = f;
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.a
    public final void b(e eVar, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.c cVar) {
        eVar.getClass();
        cVar.getClass();
        if (cVar == com.pierfrancescosoffritti.androidyoutubeplayer.core.player.c.HTML_5_PLAYER) {
            this.c = cVar;
        }
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.a
    public final void d(e eVar, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.d dVar) {
        eVar.getClass();
        dVar.getClass();
        int i = c.a[dVar.ordinal()];
        if (i == 1 || i == 2) {
            this.b = false;
        } else {
            if (i != 3) {
                return;
            }
            this.b = true;
        }
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.a
    public final void e(e eVar, String str) {
        eVar.getClass();
        this.d = str;
    }
}
