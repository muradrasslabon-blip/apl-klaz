package ebk.data.entities.models.ad;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class AdViewport implements Parcelable {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public static final w0 Companion = new w0();
    public static final Parcelable.Creator<AdViewport> CREATOR = new x0(0);

    public /* synthetic */ AdViewport(float f, float f2, float f3, float f4, int i) {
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

    public final boolean a() {
        return this.b > BitmapDescriptorFactory.HUE_RED || this.d > BitmapDescriptorFactory.HUE_RED || this.c > BitmapDescriptorFactory.HUE_RED || this.a > BitmapDescriptorFactory.HUE_RED;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdViewport)) {
            return false;
        }
        AdViewport adViewport = (AdViewport) obj;
        return Float.compare(this.a, adViewport.a) == 0 && Float.compare(this.b, adViewport.b) == 0 && Float.compare(this.c, adViewport.c) == 0 && Float.compare(this.d, adViewport.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + androidx.appcompat.app.s.b(this.c, androidx.appcompat.app.s.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "AdViewport(marginLeft=" + this.a + ", marginTop=" + this.b + ", marginRight=" + this.c + ", marginBottom=" + this.d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeFloat(this.a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.c);
        parcel.writeFloat(this.d);
    }

    public AdViewport(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }
}
