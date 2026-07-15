package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new com.google.android.exoplayer2.metadata.id3.c(10);
    public final List a;

    public SpliceScheduleCommand(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new d(parcel));
        }
        this.a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            d dVar = (d) list.get(i2);
            parcel.writeLong(dVar.a);
            parcel.writeByte(dVar.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(dVar.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(dVar.d ? (byte) 1 : (byte) 0);
            List list2 = dVar.f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                c cVar = (c) list2.get(i3);
                parcel.writeInt(cVar.a);
                parcel.writeLong(cVar.b);
            }
            parcel.writeLong(dVar.e);
            parcel.writeByte(dVar.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(dVar.h);
            parcel.writeInt(dVar.i);
            parcel.writeInt(dVar.j);
            parcel.writeInt(dVar.k);
        }
    }

    public SpliceScheduleCommand(ArrayList arrayList) {
        this.a = Collections.unmodifiableList(arrayList);
    }
}
