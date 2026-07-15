package de.kleinanzeigen.imagepicker.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Image implements Parcelable {
    public static final Parcelable.Creator<Image> CREATOR = new de.kleinanzeigen.imagepicker.capture.vm.a(4);
    public final String a;
    public final boolean b;
    public final LibraryImage c;
    public final Viewport d;
    public final String e;

    public Image(String str, boolean z, LibraryImage libraryImage, Viewport viewport, String str2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = libraryImage;
        this.d = viewport;
        this.e = str2;
    }

    public static Image a(Image image, String str, boolean z, String str2, int i) {
        if ((i & 1) != 0) {
            str = image.a;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            z = image.b;
        }
        boolean z2 = z;
        LibraryImage libraryImage = image.c;
        Viewport viewport = image.d;
        if ((i & 16) != 0) {
            str2 = image.e;
        }
        image.getClass();
        str3.getClass();
        return new Image(str3, z2, libraryImage, viewport, str2);
    }

    public final String b() {
        return this.a + "_" + this.d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Image)) {
            return false;
        }
        Image image = (Image) obj;
        return n.d(this.a, image.a) && this.b == image.b && n.d(this.c, image.c) && n.d(this.d, image.d) && n.d(this.e, image.e);
    }

    public final int hashCode() {
        int iE = s.e(this.a.hashCode() * 31, 31, this.b);
        LibraryImage libraryImage = this.c;
        int iHashCode = (iE + (libraryImage == null ? 0 : libraryImage.hashCode())) * 31;
        Viewport viewport = this.d;
        int iHashCode2 = (iHashCode + (viewport == null ? 0 : viewport.hashCode())) * 31;
        String str = this.e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbL = i.l("Image(filePath=", this.a, ", isCoverImage=", this.b, ", libraryImage=");
        sbL.append(this.c);
        sbL.append(", viewport=");
        sbL.append(this.d);
        sbL.append(", title=");
        return b0.d(this.e, ")", sbL);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeInt(this.b ? 1 : 0);
        LibraryImage libraryImage = this.c;
        if (libraryImage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            libraryImage.writeToParcel(parcel, i);
        }
        Viewport viewport = this.d;
        if (viewport == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            viewport.writeToParcel(parcel, i);
        }
        parcel.writeString(this.e);
    }
}
