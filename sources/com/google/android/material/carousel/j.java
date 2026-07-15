package com.google.android.material.carousel;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final float a;
    public final int b;
    public final List c;
    public final int d;
    public final int e;
    public final int f;

    public j(float f, ArrayList arrayList, int i, int i2, int i3) {
        this.a = f;
        this.c = Collections.unmodifiableList(arrayList);
        this.d = i;
        this.e = i2;
        while (i <= i2) {
            if (((i) arrayList.get(i)).f == BitmapDescriptorFactory.HUE_RED) {
                this.b++;
            }
            i++;
        }
        this.f = i3;
    }

    public final i a() {
        return (i) this.c.get(this.d);
    }

    public final i b() {
        return (i) this.c.get(0);
    }

    public final i c() {
        return (i) this.c.get(this.e);
    }

    public final i d() {
        return (i) this.c.get(r1.size() - 1);
    }
}
