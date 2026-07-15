package ebk.ui.search2.srp;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.search.SavedSearch;
import ebk.ui.search2.srp.entities.SRPQueryData;
import ebk.ui.search2.srp.entities.SRPStartOrigin;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                parcel.getClass();
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                int i3 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
                return new FilterParams(linkedHashMap, linkedHashMap2);
            case 1:
                parcel.getClass();
                return new SRPInitData(SRPStartOrigin.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : FilterParams.CREATOR.createFromParcel(parcel), (SavedSearch) parcel.readParcelable(SRPInitData.class.getClassLoader()), parcel.readInt() != 0, (SRPQueryData) parcel.readParcelable(SRPInitData.class.getClassLoader()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
            default:
                parcel.getClass();
                int i5 = parcel.readInt();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    linkedHashMap3.put(parcel.readString(), parcel.readString());
                }
                return new StringMapArg(linkedHashMap3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new FilterParams[i];
            case 1:
                return new SRPInitData[i];
            default:
                return new StringMapArg[i];
        }
    }
}
