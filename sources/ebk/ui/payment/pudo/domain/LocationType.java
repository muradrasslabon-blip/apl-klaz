package ebk.ui.payment.pudo.domain;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.payment.offer.d;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationType implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ LocationType[] $VALUES;
    public static final Parcelable.Creator<LocationType> CREATOR;
    public static final LocationType LOCKER_DHL = new LocationType("LOCKER_DHL", 0);
    public static final LocationType LOCKER_GLS = new LocationType("LOCKER_GLS", 1);
    public static final LocationType LOCKER_HERMES = new LocationType("LOCKER_HERMES", 2);
    public static final LocationType LOCKER = new LocationType("LOCKER", 3);
    public static final LocationType PARCEL_SHOP_DHL = new LocationType("PARCEL_SHOP_DHL", 4);
    public static final LocationType PARCEL_SHOP_GLS = new LocationType("PARCEL_SHOP_GLS", 5);
    public static final LocationType PARCEL_SHOP_HERMES = new LocationType("PARCEL_SHOP_HERMES", 6);
    public static final LocationType PARCEL_SHOP = new LocationType("PARCEL_SHOP", 7);

    private static final /* synthetic */ LocationType[] $values() {
        return new LocationType[]{LOCKER_DHL, LOCKER_GLS, LOCKER_HERMES, LOCKER, PARCEL_SHOP_DHL, PARCEL_SHOP_GLS, PARCEL_SHOP_HERMES, PARCEL_SHOP};
    }

    static {
        LocationType[] locationTypeArr$values = $values();
        $VALUES = locationTypeArr$values;
        $ENTRIES = g0.d(locationTypeArr$values);
        CREATOR = new d(28);
    }

    private LocationType(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static LocationType valueOf(String str) {
        return (LocationType) Enum.valueOf(LocationType.class, str);
    }

    public static LocationType[] values() {
        return (LocationType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
