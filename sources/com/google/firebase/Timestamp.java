package com.google.firebase;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import io.ktor.http.r;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Timestamp implements Comparable<Timestamp>, Parcelable {
    public static final Parcelable.Creator<Timestamp> CREATOR = new j();
    public final long a;
    public final int b;

    public Timestamp(long j, int i) {
        if (i < 0 || i >= 1000000000) {
            okhttp3.internal.f.o(s.l(i, "Timestamp nanoseconds out of range: "));
            throw null;
        }
        if (-62135596800L > j || j >= 253402300800L) {
            okhttp3.internal.f.o(s.o(j, "Timestamp seconds out of range: "));
            throw null;
        }
        this.a = j;
        this.b = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Timestamp timestamp) {
        Timestamp timestamp2 = timestamp;
        timestamp2.getClass();
        Function1[] function1Arr = {k.b, l.b};
        for (int i = 0; i < 2; i++) {
            Function1 function1 = function1Arr[i];
            int iA = r.a((Comparable) function1.invoke(this), (Comparable) function1.invoke(timestamp2));
            if (iA != 0) {
                return iA;
            }
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        int iA;
        if (obj != this) {
            if (obj instanceof Timestamp) {
                Timestamp timestamp = (Timestamp) obj;
                Function1[] function1Arr = {k.b, l.b};
                int i = 0;
                while (true) {
                    if (i >= 2) {
                        iA = 0;
                        break;
                    }
                    Function1 function1 = function1Arr[i];
                    iA = r.a((Comparable) function1.invoke(this), (Comparable) function1.invoke(timestamp));
                    if (iA != 0) {
                        break;
                    }
                    i++;
                }
                if (iA == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.a;
        return (((((int) j) * 1369) + ((int) (j >> 32))) * 37) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timestamp(seconds=");
        sb.append(this.a);
        sb.append(", nanoseconds=");
        return s.u(sb, this.b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeLong(this.a);
        parcel.writeInt(this.b);
    }
}
