package ebk.ui.plp.state;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ProTrialModelState implements Parcelable {
    public static final Parcelable.Creator<ProTrialModelState> CREATOR = new ebk.ui.payment.pudo.domain.c(22);
    public final int a;
    public final ebk.data.entities.models.biz_subscription.u b;
    public final List c;

    public /* synthetic */ ProTrialModelState(int i, ebk.data.entities.models.biz_subscription.u uVar, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : uVar, (List) null);
    }

    public static ProTrialModelState a(ProTrialModelState proTrialModelState, ebk.data.entities.models.biz_subscription.u uVar, List list, int i) {
        int i2 = proTrialModelState.a;
        if ((i & 2) != 0) {
            uVar = proTrialModelState.b;
        }
        if ((i & 4) != 0) {
            list = proTrialModelState.c;
        }
        proTrialModelState.getClass();
        return new ProTrialModelState(i2, uVar, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProTrialModelState)) {
            return false;
        }
        ProTrialModelState proTrialModelState = (ProTrialModelState) obj;
        return this.a == proTrialModelState.a && this.b == proTrialModelState.b && kotlin.jvm.internal.n.d(this.c, proTrialModelState.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        ebk.data.entities.models.biz_subscription.u uVar = this.b;
        int iHashCode2 = (iHashCode + (uVar == null ? 0 : uVar.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProTrialModelState(scrollPosition=");
        sb.append(this.a);
        sb.append(", selectedCategoryCluster=");
        sb.append(this.b);
        sb.append(", bottomSheetCategories=");
        return androidx.appcompat.app.s.w(sb, this.c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a);
        ebk.data.entities.models.biz_subscription.u uVar = this.b;
        if (uVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(uVar.name());
        }
    }

    public ProTrialModelState(int i, ebk.data.entities.models.biz_subscription.u uVar, List list) {
        this.a = i;
        this.b = uVar;
        this.c = list;
    }
}
