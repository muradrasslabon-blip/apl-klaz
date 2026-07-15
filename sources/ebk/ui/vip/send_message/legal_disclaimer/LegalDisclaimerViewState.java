package ebk.ui.vip.send_message.legal_disclaimer;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.internal.data.model.i;
import ebk.ui.select_account_type.c;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class LegalDisclaimerViewState implements Parcelable {
    public static final Parcelable.Creator<LegalDisclaimerViewState> CREATOR = new c(23);
    public final List a;
    public final Set b;

    public LegalDisclaimerViewState(List list, Set set) {
        list.getClass();
        set.getClass();
        this.a = list;
        this.b = set;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegalDisclaimerViewState)) {
            return false;
        }
        LegalDisclaimerViewState legalDisclaimerViewState = (LegalDisclaimerViewState) obj;
        return n.d(this.a, legalDisclaimerViewState.a) && n.d(this.b, legalDisclaimerViewState.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LegalDisclaimerViewState(legalDisclaimers=" + this.a + ", expandedDisclaimerIndices=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itP = i.p(this.a, parcel);
        while (itP.hasNext()) {
            parcel.writeParcelable((Parcelable) itP.next(), i);
        }
        Set set = this.b;
        parcel.writeInt(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            parcel.writeInt(((Number) it.next()).intValue());
        }
    }
}
