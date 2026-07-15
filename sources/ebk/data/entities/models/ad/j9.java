package ebk.data.entities.models.ad;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j9 {
    public static final i9 Companion = new i9();
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public /* synthetic */ j9(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) == 0) {
            this.a = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.a = f;
        }
        if ((i & 2) == 0) {
            this.b = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.b = f2;
        }
        if ((i & 4) == 0) {
            this.c = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.c = f3;
        }
        if ((i & 8) == 0) {
            this.d = BitmapDescriptorFactory.HUE_RED;
        } else {
            this.d = f4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j9)) {
            return false;
        }
        j9 j9Var = (j9) obj;
        return Float.compare(this.a, j9Var.a) == 0 && Float.compare(this.b, j9Var.b) == 0 && Float.compare(this.c, j9Var.c) == 0 && Float.compare(this.d, j9Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + androidx.appcompat.app.s.b(this.c, androidx.appcompat.app.s.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Viewport(marginTop=" + this.a + ", marginBottom=" + this.b + ", marginRight=" + this.c + ", marginLeft=" + this.d + ")";
    }
}
