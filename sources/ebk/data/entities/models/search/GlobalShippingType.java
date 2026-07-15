package ebk.data.entities.models.search;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.contact.v;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class GlobalShippingType implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ GlobalShippingType[] $VALUES;
    private static final kotlin.h $cachedSerializer$delegate;
    public static final Parcelable.Creator<GlobalShippingType> CREATOR;
    public static final a Companion;
    private final String value;
    public static final GlobalShippingType SHIPPING_ALL = new GlobalShippingType("SHIPPING_ALL", 0, "");
    public static final GlobalShippingType SHIPPING_POSSIBLE = new GlobalShippingType("SHIPPING_POSSIBLE", 1, "POSSIBLE");
    public static final GlobalShippingType SHIPPING_PICK_UP_ONLY = new GlobalShippingType("SHIPPING_PICK_UP_ONLY", 2, "PICK_UP_ONLY");

    private static final /* synthetic */ GlobalShippingType[] $values() {
        return new GlobalShippingType[]{SHIPPING_ALL, SHIPPING_POSSIBLE, SHIPPING_PICK_UP_ONLY};
    }

    static {
        GlobalShippingType[] globalShippingTypeArr$values = $values();
        $VALUES = globalShippingTypeArr$values;
        $ENTRIES = g0.d(globalShippingTypeArr$values);
        Companion = new a();
        CREATOR = new v(13);
        $cachedSerializer$delegate = kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.returns_warranty.g(2));
    }

    private GlobalShippingType(String str, int i, String str2) {
        this.value = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.b _init_$_anonymous_() {
        GlobalShippingType[] globalShippingTypeArrValues = values();
        globalShippingTypeArrValues.getClass();
        return new de.kleinanzeigen.liberty.ads_configuration.a("ebk.data.entities.models.search.GlobalShippingType", (Enum[]) globalShippingTypeArrValues);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static GlobalShippingType valueOf(String str) {
        return (GlobalShippingType) Enum.valueOf(GlobalShippingType.class, str);
    }

    public static GlobalShippingType[] values() {
        return (GlobalShippingType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(name());
    }
}
