package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.sessions.core.internal.data.model.i;
import com.google.android.exoplayer2.f0;
import com.google.android.exoplayer2.util.v;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new i(23);
    public final String b;
    public final String c;
    public final int d;
    public final byte[] e;

    public ApicFrame(Parcel parcel) {
        super("APIC");
        String string = parcel.readString();
        int i = v.a;
        this.b = string;
        this.c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.createByteArray();
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final void U(f0 f0Var) {
        f0Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ApicFrame.class == obj.getClass()) {
            ApicFrame apicFrame = (ApicFrame) obj;
            if (this.d == apicFrame.d && v.a(this.b, apicFrame.b) && v.a(this.c, apicFrame.c) && Arrays.equals(this.e, apicFrame.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (527 + this.d) * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return Arrays.hashCode(this.e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public final String toString() {
        String str = this.a;
        int iA = com.adyen.checkout.components.core.internal.data.model.i.a(25, str);
        String str2 = this.b;
        int iA2 = com.adyen.checkout.components.core.internal.data.model.i.a(iA, str2);
        String str3 = this.c;
        StringBuilder sbK = com.adyen.checkout.components.core.internal.data.model.i.k(str, ": mimeType=", str2, ", description=", com.adyen.checkout.components.core.internal.data.model.i.a(iA2, str3));
        sbK.append(str3);
        return sbK.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeByteArray(this.e);
    }

    public ApicFrame(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }
}
