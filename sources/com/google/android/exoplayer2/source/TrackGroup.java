package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new com.google.android.exoplayer2.metadata.id3.c(15);
    public final int a;
    public final Format[] b;
    public int c;

    public TrackGroup(Format... formatArr) {
        com.google.android.exoplayer2.util.a.i(formatArr.length > 0);
        this.b = formatArr;
        this.a = formatArr.length;
        String str = formatArr[0].c;
        str = (str == null || str.equals("und")) ? "" : str;
        int i = formatArr[0].e | 16384;
        for (int i2 = 1; i2 < formatArr.length; i2++) {
            String str2 = formatArr[i2].c;
            if (!str.equals((str2 == null || str2.equals("und")) ? "" : str2)) {
                a(i2, "languages", formatArr[0].c, formatArr[i2].c);
                return;
            } else {
                if (i != (formatArr[i2].e | 16384)) {
                    a(i2, "role flags", Integer.toBinaryString(formatArr[0].e), Integer.toBinaryString(formatArr[i2].e));
                    return;
                }
            }
        }
    }

    public static void a(int i, String str, String str2, String str3) {
        StringBuilder sbK = com.adyen.checkout.components.core.internal.data.model.i.k("Different ", str, " combined in one TrackGroup: '", str2, com.adyen.checkout.components.core.internal.data.model.i.a(com.adyen.checkout.components.core.internal.data.model.i.a(str.length() + 78, str2), str3));
        com.adyen.checkout.components.core.internal.data.model.i.A(sbK, "' (track 0) and '", str3, "' (track ", i);
        sbK.append(")");
        com.google.android.exoplayer2.util.a.o("TrackGroup", "", new IllegalStateException(sbK.toString()));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TrackGroup.class == obj.getClass()) {
            TrackGroup trackGroup = (TrackGroup) obj;
            if (this.a == trackGroup.a && Arrays.equals(this.b, trackGroup.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = 527 + Arrays.hashCode(this.b);
        }
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        parcel.writeInt(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            parcel.writeParcelable(this.b[i3], 0);
        }
    }

    public TrackGroup(Parcel parcel) {
        int i = parcel.readInt();
        this.a = i;
        this.b = new Format[i];
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }
}
