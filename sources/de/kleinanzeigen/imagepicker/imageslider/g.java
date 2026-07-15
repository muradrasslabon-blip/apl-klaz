package de.kleinanzeigen.imagepicker.imageslider;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final String a;
    public final boolean b;
    public final String c;

    public g(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.n.d(this.a, gVar.a) && this.b == gVar.b && kotlin.jvm.internal.n.d(this.c, gVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.appcompat.app.s.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return b0.d(this.c, ")", com.adyen.checkout.components.core.internal.data.model.i.l("ImageSliderImageItem(storagePath=", this.a, ", isSelected=", this.b, ", key="));
    }
}
