package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.sessions.core.internal.data.model.i;
import com.google.android.exoplayer2.util.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new i(27);
    public final String b;
    public final String c;
    public final String d;

    public CommentFrame(Parcel parcel) {
        super("COMM");
        String string = parcel.readString();
        int i = v.a;
        this.b = string;
        this.c = parcel.readString();
        this.d = parcel.readString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CommentFrame.class == obj.getClass()) {
            CommentFrame commentFrame = (CommentFrame) obj;
            if (v.a(this.c, commentFrame.c) && v.a(this.b, commentFrame.b) && v.a(this.d, commentFrame.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public final String toString() {
        String str = this.a;
        int iA = com.adyen.checkout.components.core.internal.data.model.i.a(25, str);
        String str2 = this.b;
        int iA2 = com.adyen.checkout.components.core.internal.data.model.i.a(iA, str2);
        String str3 = this.c;
        StringBuilder sbK = com.adyen.checkout.components.core.internal.data.model.i.k(str, ": language=", str2, ", description=", com.adyen.checkout.components.core.internal.data.model.i.a(iA2, str3));
        sbK.append(str3);
        return sbK.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.d);
    }

    public CommentFrame(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }
}
