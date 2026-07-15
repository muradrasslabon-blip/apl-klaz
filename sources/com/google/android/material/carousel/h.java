package com.google.android.material.carousel;

import com.braze.l1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final float a;
    public final int b;
    public i d;
    public i e;
    public final ArrayList c = new ArrayList();
    public int f = -1;
    public int g = -1;
    public float h = BitmapDescriptorFactory.HUE_RED;
    public int i = -1;

    public h(float f, int i) {
        this.a = f;
        this.b = i;
    }

    public final void a(float f, float f2, float f3, boolean z, boolean z2) {
        float fAbs;
        float f4 = f3 / 2.0f;
        float f5 = f - f4;
        float f6 = f4 + f;
        float f7 = this.b;
        if (f6 > f7) {
            fAbs = Math.abs(f6 - Math.max(f6 - f3, f7));
        } else {
            fAbs = BitmapDescriptorFactory.HUE_RED;
            if (f5 < BitmapDescriptorFactory.HUE_RED) {
                fAbs = Math.abs(f5 - Math.min(f5 + f3, BitmapDescriptorFactory.HUE_RED));
            }
        }
        b(f, f2, f3, z, z2, fAbs, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
    }

    public final void b(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5, float f6) {
        if (f3 <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        ArrayList arrayList = this.c;
        if (z2) {
            if (z) {
                com.google.gson.internal.b.n("Anchor keylines cannot be focal.");
                return;
            }
            int i = this.i;
            if (i != -1 && i != 0) {
                com.google.gson.internal.b.n("Anchor keylines must be either the first or last keyline.");
                return;
            }
            this.i = arrayList.size();
        }
        i iVar = new i(Float.MIN_VALUE, f, f2, f3, z2, f4, f5, f6);
        i iVar2 = this.d;
        if (z) {
            if (iVar2 == null) {
                this.d = iVar;
                this.f = arrayList.size();
            }
            if (this.g != -1 && arrayList.size() - this.g > 1) {
                com.google.gson.internal.b.n("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                return;
            } else if (f3 != this.d.d) {
                com.google.gson.internal.b.n("Keylines that are marked as focal must all have the same masked item size.");
                return;
            } else {
                this.e = iVar;
                this.g = arrayList.size();
            }
        } else if (iVar2 == null && f3 < this.h) {
            com.google.gson.internal.b.n("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
            return;
        } else if (this.e != null && f3 > this.h) {
            com.google.gson.internal.b.n("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
            return;
        }
        this.h = f3;
        arrayList.add(iVar);
    }

    public final void c(float f, float f2, int i, boolean z, float f3) {
        if (i <= 0 || f3 <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            a((i2 * f3) + f, f2, f3, z, false);
        }
    }

    public final j d() {
        if (this.d == null) {
            l1.a("There must be a keyline marked as focal.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.c;
            if (i >= arrayList2.size()) {
                return new j(this.a, arrayList, this.f, this.g, this.b);
            }
            i iVar = (i) arrayList2.get(i);
            float f = this.d.b;
            float f2 = this.f;
            float f3 = this.a;
            arrayList.add(new i((i * f3) + (f - (f2 * f3)), iVar.b, iVar.c, iVar.d, iVar.e, iVar.f, iVar.g, iVar.h));
            i++;
        }
    }
}
