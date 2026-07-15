package ebk.data.entities.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class ClickableOptionsMapWrapper implements Parcelable {
    public final Map a;
    public static final l0 Companion = new l0();
    public static final Parcelable.Creator<ClickableOptionsMapWrapper> CREATOR = new de.kleinanzeigen.imagepicker.capture.vm.a(20);
    public static final kotlin.h[] b = {kotlin.j.e(kotlin.k.PUBLICATION, new ebk.core.service_locator.j(26))};

    public /* synthetic */ ClickableOptionsMapWrapper(int i, Map map) {
        if ((i & 1) == 0) {
            this.a = kotlin.collections.h0.a;
        } else {
            this.a = map;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClickableOptionsMapWrapper) && kotlin.jvm.internal.n.d(this.a, ((ClickableOptionsMapWrapper) obj).a);
    }

    public final int hashCode() {
        Map map = this.a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "ClickableOptionsMapWrapper(clickableOptions=" + this.a + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Map map = this.a;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p((List) entry.getValue(), parcel);
            while (itP.hasNext()) {
                ((ClickableOption) itP.next()).writeToParcel(parcel, i);
            }
        }
    }

    public ClickableOptionsMapWrapper(Map map) {
        this.a = map;
    }
}
