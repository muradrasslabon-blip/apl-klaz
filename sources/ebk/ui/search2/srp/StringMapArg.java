package ebk.ui.search2.srp;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class StringMapArg implements Parcelable {
    public static final int $stable = 0;
    private final Map<String, String> value;
    public static final f Companion = new f();
    public static final Parcelable.Creator<StringMapArg> CREATOR = new a(2);

    public StringMapArg(Map<String, String> map) {
        map.getClass();
        this.value = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StringMapArg copy$default(StringMapArg stringMapArg, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = stringMapArg.value;
        }
        return stringMapArg.copy(map);
    }

    public final Map<String, String> component1() {
        return this.value;
    }

    public final StringMapArg copy(Map<String, String> map) {
        map.getClass();
        return new StringMapArg(map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StringMapArg) && n.d(this.value, ((StringMapArg) obj).value);
    }

    public final Map<String, String> getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public String toString() {
        return "StringMapArg(value=" + this.value + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Map<String, String> map = this.value;
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }
}
