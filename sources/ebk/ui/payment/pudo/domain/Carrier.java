package ebk.ui.payment.pudo.domain;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.payment.offer.d;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Carrier implements Parcelable {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ Carrier[] $VALUES;
    public static final Parcelable.Creator<Carrier> CREATOR;
    public static final Carrier DHL = new Carrier("DHL", 0);
    public static final Carrier GLS = new Carrier("GLS", 1);
    public static final Carrier HERMES = new Carrier("HERMES", 2);

    private static final /* synthetic */ Carrier[] $values() {
        return new Carrier[]{DHL, GLS, HERMES};
    }

    static {
        Carrier[] carrierArr$values = $values();
        $VALUES = carrierArr$values;
        $ENTRIES = g0.d(carrierArr$values);
        CREATOR = new d(26);
    }

    private Carrier(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static Carrier valueOf(String str) {
        return (Carrier) Enum.valueOf(Carrier.class, str);
    }

    public static Carrier[] values() {
        return (Carrier[]) $VALUES.clone();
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
