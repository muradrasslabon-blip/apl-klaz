package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Format implements Parcelable {
    public static final Parcelable.Creator<Format> CREATOR = new com.adyen.checkout.sessions.core.internal.data.model.i(16);
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final Class E;
    public int F;
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final Metadata j;
    public final String k;
    public final String l;
    public final int m;
    public final List n;
    public final DrmInitData o;
    public final long p;
    public final int q;
    public final int r;
    public final float s;
    public final int t;
    public final float u;
    public final byte[] v;
    public final int w;
    public final ColorInfo x;
    public final int y;
    public final int z;

    public Format(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        int i = parcel.readInt();
        this.f = i;
        int i2 = parcel.readInt();
        this.g = i2;
        this.h = i2 != -1 ? i2 : i;
        this.i = parcel.readString();
        this.j = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readInt();
        int i3 = parcel.readInt();
        this.n = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            List list = this.n;
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bArrCreateByteArray.getClass();
            list.add(bArrCreateByteArray);
        }
        DrmInitData drmInitData = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.o = drmInitData;
        this.p = parcel.readLong();
        this.q = parcel.readInt();
        this.r = parcel.readInt();
        this.s = parcel.readFloat();
        this.t = parcel.readInt();
        this.u = parcel.readFloat();
        int i5 = com.google.android.exoplayer2.util.v.a;
        this.v = parcel.readInt() != 0 ? parcel.createByteArray() : null;
        this.w = parcel.readInt();
        this.x = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.y = parcel.readInt();
        this.z = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.D = parcel.readInt();
        this.E = drmInitData != null ? com.google.android.exoplayer2.drm.j.class : null;
    }

    public final a0 a() {
        a0 a0Var = new a0();
        a0Var.a = this.a;
        a0Var.b = this.b;
        a0Var.c = this.c;
        a0Var.d = this.d;
        a0Var.e = this.e;
        a0Var.f = this.f;
        a0Var.g = this.g;
        a0Var.h = this.i;
        a0Var.i = this.j;
        a0Var.j = this.k;
        a0Var.k = this.l;
        a0Var.l = this.m;
        a0Var.m = this.n;
        a0Var.n = this.o;
        a0Var.o = this.p;
        a0Var.p = this.q;
        a0Var.q = this.r;
        a0Var.r = this.s;
        a0Var.s = this.t;
        a0Var.t = this.u;
        a0Var.u = this.v;
        a0Var.v = this.w;
        a0Var.w = this.x;
        a0Var.x = this.y;
        a0Var.y = this.z;
        a0Var.z = this.A;
        a0Var.A = this.B;
        a0Var.B = this.C;
        a0Var.C = this.D;
        a0Var.D = this.E;
        return a0Var;
    }

    public final boolean b(Format format) {
        List list = this.n;
        if (list.size() != format.n.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) format.n.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && Format.class == obj.getClass()) {
            Format format = (Format) obj;
            int i2 = this.F;
            if ((i2 == 0 || (i = format.F) == 0 || i2 == i) && this.d == format.d && this.e == format.e && this.f == format.f && this.g == format.g && this.m == format.m && this.p == format.p && this.q == format.q && this.r == format.r && this.t == format.t && this.w == format.w && this.y == format.y && this.z == format.z && this.A == format.A && this.B == format.B && this.C == format.C && this.D == format.D && Float.compare(this.s, format.s) == 0 && Float.compare(this.u, format.u) == 0 && com.google.android.exoplayer2.util.v.a(this.E, format.E) && com.google.android.exoplayer2.util.v.a(this.a, format.a) && com.google.android.exoplayer2.util.v.a(this.b, format.b) && com.google.android.exoplayer2.util.v.a(this.i, format.i) && com.google.android.exoplayer2.util.v.a(this.k, format.k) && com.google.android.exoplayer2.util.v.a(this.l, format.l) && com.google.android.exoplayer2.util.v.a(this.c, format.c) && Arrays.equals(this.v, format.v) && com.google.android.exoplayer2.util.v.a(this.j, format.j) && com.google.android.exoplayer2.util.v.a(this.x, format.x) && com.google.android.exoplayer2.util.v.a(this.o, format.o) && b(format)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.F == 0) {
            String str = this.a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31;
            String str4 = this.i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.j;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : Arrays.hashCode(metadata.a))) * 31;
            String str5 = this.k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.l;
            int iFloatToIntBits = (((((((((((((((Float.floatToIntBits(this.u) + ((((Float.floatToIntBits(this.s) + ((((((((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.m) * 31) + ((int) this.p)) * 31) + this.q) * 31) + this.r) * 31)) * 31) + this.t) * 31)) * 31) + this.w) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31;
            Class cls = this.E;
            this.F = iFloatToIntBits + (cls != null ? cls.hashCode() : 0);
        }
        return this.F;
    }

    public final String toString() {
        String str = this.a;
        int iA = com.adyen.checkout.components.core.internal.data.model.i.a(104, str);
        String str2 = this.b;
        int iA2 = com.adyen.checkout.components.core.internal.data.model.i.a(iA, str2);
        String str3 = this.k;
        int iA3 = com.adyen.checkout.components.core.internal.data.model.i.a(iA2, str3);
        String str4 = this.l;
        int iA4 = com.adyen.checkout.components.core.internal.data.model.i.a(iA3, str4);
        String str5 = this.i;
        int iA5 = com.adyen.checkout.components.core.internal.data.model.i.a(iA4, str5);
        String str6 = this.c;
        StringBuilder sbK = com.adyen.checkout.components.core.internal.data.model.i.k("Format(", str, ", ", str2, com.adyen.checkout.components.core.internal.data.model.i.a(iA5, str6));
        androidx.compose.material.c.A(sbK, ", ", str3, ", ", str4);
        com.adyen.checkout.components.core.internal.data.model.i.A(sbK, ", ", str5, ", ", this.h);
        com.adyen.checkout.components.core.internal.data.model.i.A(sbK, ", ", str6, ", [", this.q);
        sbK.append(", ");
        sbK.append(this.r);
        sbK.append(", ");
        sbK.append(this.s);
        androidx.compose.material.c.x(sbK, "], [", this.y, ", ", this.z);
        sbK.append("])");
        return sbK.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeString(this.i);
        parcel.writeParcelable(this.j, 0);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeInt(this.m);
        List list = this.n;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray((byte[]) list.get(i2));
        }
        parcel.writeParcelable(this.o, 0);
        parcel.writeLong(this.p);
        parcel.writeInt(this.q);
        parcel.writeInt(this.r);
        parcel.writeFloat(this.s);
        parcel.writeInt(this.t);
        parcel.writeFloat(this.u);
        byte[] bArr = this.v;
        int i3 = bArr != null ? 1 : 0;
        int i4 = com.google.android.exoplayer2.util.v.a;
        parcel.writeInt(i3);
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.w);
        parcel.writeParcelable(this.x, i);
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
    }

    public Format(a0 a0Var) {
        this.a = a0Var.a;
        this.b = a0Var.b;
        this.c = com.google.android.exoplayer2.util.v.s(a0Var.c);
        this.d = a0Var.d;
        this.e = a0Var.e;
        int i = a0Var.f;
        this.f = i;
        int i2 = a0Var.g;
        this.g = i2;
        this.h = i2 != -1 ? i2 : i;
        this.i = a0Var.h;
        this.j = a0Var.i;
        this.k = a0Var.j;
        this.l = a0Var.k;
        this.m = a0Var.l;
        List list = a0Var.m;
        this.n = list == null ? Collections.EMPTY_LIST : list;
        DrmInitData drmInitData = a0Var.n;
        this.o = drmInitData;
        this.p = a0Var.o;
        this.q = a0Var.p;
        this.r = a0Var.q;
        this.s = a0Var.r;
        int i3 = a0Var.s;
        this.t = i3 == -1 ? 0 : i3;
        float f = a0Var.t;
        this.u = f == -1.0f ? 1.0f : f;
        this.v = a0Var.u;
        this.w = a0Var.v;
        this.x = a0Var.w;
        this.y = a0Var.x;
        this.z = a0Var.y;
        this.A = a0Var.z;
        int i4 = a0Var.A;
        this.B = i4 == -1 ? 0 : i4;
        int i5 = a0Var.B;
        this.C = i5 != -1 ? i5 : 0;
        this.D = a0Var.C;
        Class cls = a0Var.D;
        if (cls == null && drmInitData != null) {
            this.E = com.google.android.exoplayer2.drm.j.class;
        } else {
            this.E = cls;
        }
    }
}
