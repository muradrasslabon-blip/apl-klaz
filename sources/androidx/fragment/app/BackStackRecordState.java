package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new b(0);
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int g;
    public final int h;
    public final CharSequence i;
    public final int j;
    public final CharSequence k;
    public final ArrayList l;
    public final ArrayList m;
    public final boolean n;

    public BackStackRecordState(a aVar) {
        int size = aVar.a.size();
        this.a = new int[size * 6];
        if (!aVar.g) {
            com.braze.l1.a("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            u1 u1Var = (u1) aVar.a.get(i2);
            int i3 = i + 1;
            this.a[i] = u1Var.a;
            ArrayList arrayList = this.b;
            Fragment fragment = u1Var.b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.a;
            iArr[i3] = u1Var.c ? 1 : 0;
            iArr[i + 2] = u1Var.d;
            iArr[i + 3] = u1Var.e;
            int i4 = i + 5;
            iArr[i + 4] = u1Var.f;
            i += 6;
            iArr[i4] = u1Var.g;
            this.c[i2] = u1Var.h.ordinal();
            this.d[i2] = u1Var.i.ordinal();
        }
        this.e = aVar.f;
        this.f = aVar.i;
        this.g = aVar.t;
        this.h = aVar.j;
        this.i = aVar.k;
        this.j = aVar.l;
        this.k = aVar.m;
        this.l = aVar.n;
        this.m = aVar.o;
        this.n = aVar.p;
    }

    public final void a(a aVar) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            boolean z = true;
            if (i >= iArr.length) {
                aVar.f = this.e;
                aVar.i = this.f;
                aVar.g = true;
                aVar.j = this.h;
                aVar.k = this.i;
                aVar.l = this.j;
                aVar.m = this.k;
                aVar.n = this.l;
                aVar.o = this.m;
                aVar.p = this.n;
                return;
            }
            u1 u1Var = new u1();
            int i3 = i + 1;
            u1Var.a = iArr[i];
            if (FragmentManager.L(2)) {
                Objects.toString(aVar);
                int i4 = iArr[i3];
            }
            u1Var.h = Lifecycle.State.values()[this.c[i2]];
            u1Var.i = Lifecycle.State.values()[this.d[i2]];
            int i5 = i + 2;
            if (iArr[i3] == 0) {
                z = false;
            }
            u1Var.c = z;
            int i6 = iArr[i5];
            u1Var.d = i6;
            int i7 = iArr[i + 3];
            u1Var.e = i7;
            int i8 = i + 5;
            int i9 = iArr[i + 4];
            u1Var.f = i9;
            i += 6;
            int i10 = iArr[i8];
            u1Var.g = i10;
            aVar.b = i6;
            aVar.c = i7;
            aVar.d = i9;
            aVar.e = i10;
            aVar.c(u1Var);
            i2++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.i = (CharSequence) creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) creator.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
