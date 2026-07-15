package ebk.ui.ces;

import android.os.Parcel;
import android.os.Parcelable;
import de.kleinanzeigen.imagepicker.editor.composables.i;
import ebk.core.navigator.DialogInitData;
import ebk.core.tracking.meridian.constants.f;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.ces.h;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class CESDialogInitData implements DialogInitData<b> {
    public static final Parcelable.Creator<CESDialogInitData> CREATOR = new ebk.ui.auth.authentication.state.b(22);
    public final int a;
    public final Ad b;
    public final f c;
    public final h d;

    public CESDialogInitData(int i, Ad ad, f fVar, h hVar) {
        ad.getClass();
        fVar.getClass();
        hVar.getClass();
        this.a = i;
        this.b = ad;
        this.c = fVar;
        this.d = hVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CESDialogInitData)) {
            return false;
        }
        CESDialogInitData cESDialogInitData = (CESDialogInitData) obj;
        return this.a == cESDialogInitData.a && n.d(this.b, cESDialogInitData.b) && this.c == cESDialogInitData.c && this.d == cESDialogInitData.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + i.b(this.b, Integer.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        return "CESDialogInitData(title=" + this.a + ", ad=" + this.b + ", screenName=" + this.c + ", touchpoint=" + this.d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeString(this.c.name());
        parcel.writeString(this.d.name());
    }
}
