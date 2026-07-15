package ebk.data.entities.models.ad;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public abstract class AdDisplayOptions implements Parcelable {
    public static final t Companion = new t();
    public static final kotlin.h a = kotlin.j.e(kotlin.k.PUBLICATION, new d(9));

    public abstract String a();

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    @kotlinx.serialization.g
    public static final class StringDisplayOption extends AdDisplayOptions {
        public final String b;
        public final String c;
        public static final v Companion = new v();
        public static final Parcelable.Creator<StringDisplayOption> CREATOR = new w();

        public /* synthetic */ StringDisplayOption(int i, String str, String str2) {
            if (3 != (i & 3)) {
                kotlinx.serialization.internal.z0.j(i, 3, u.a.getDescriptor());
                throw null;
            }
            this.b = str;
            this.c = str2;
        }

        @Override // ebk.data.entities.models.ad.AdDisplayOptions
        public final String a() {
            return this.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StringDisplayOption)) {
                return false;
            }
            StringDisplayOption stringDisplayOption = (StringDisplayOption) obj;
            return kotlin.jvm.internal.n.d(this.b, stringDisplayOption.b) && kotlin.jvm.internal.n.d(this.c, stringDisplayOption.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + (this.b.hashCode() * 31);
        }

        public final String toString() {
            return androidx.compose.material.c.i("StringDisplayOption(name=", this.b, ", value=", this.c, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b);
            parcel.writeString(this.c);
        }

        public StringDisplayOption(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.b = str;
            this.c = str2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    @kotlinx.serialization.g
    public static final class BooleanDisplayOption extends AdDisplayOptions {
        public final String b;
        public final boolean c;
        public final AdDisplayOptionAction d;
        public static final r Companion = new r();
        public static final Parcelable.Creator<BooleanDisplayOption> CREATOR = new s();

        public /* synthetic */ BooleanDisplayOption(int i, String str, boolean z, AdDisplayOptionAction adDisplayOptionAction) {
            if (1 != (i & 1)) {
                kotlinx.serialization.internal.z0.j(i, 1, q.a.getDescriptor());
                throw null;
            }
            this.b = str;
            if ((i & 2) == 0) {
                this.c = false;
            } else {
                this.c = z;
            }
            if ((i & 4) == 0) {
                this.d = null;
            } else {
                this.d = adDisplayOptionAction;
            }
        }

        @Override // ebk.data.entities.models.ad.AdDisplayOptions
        public final String a() {
            return this.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BooleanDisplayOption)) {
                return false;
            }
            BooleanDisplayOption booleanDisplayOption = (BooleanDisplayOption) obj;
            return kotlin.jvm.internal.n.d(this.b, booleanDisplayOption.b) && this.c == booleanDisplayOption.c && kotlin.jvm.internal.n.d(this.d, booleanDisplayOption.d);
        }

        public final int hashCode() {
            int iE = androidx.appcompat.app.s.e(this.b.hashCode() * 31, 31, this.c);
            AdDisplayOptionAction adDisplayOptionAction = this.d;
            return iE + (adDisplayOptionAction == null ? 0 : adDisplayOptionAction.hashCode());
        }

        public final String toString() {
            StringBuilder sbL = com.adyen.checkout.components.core.internal.data.model.i.l("BooleanDisplayOption(name=", this.b, ", value=", this.c, ", action=");
            sbL.append(this.d);
            sbL.append(")");
            return sbL.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b);
            parcel.writeInt(this.c ? 1 : 0);
            AdDisplayOptionAction adDisplayOptionAction = this.d;
            if (adDisplayOptionAction == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                adDisplayOptionAction.writeToParcel(parcel, i);
            }
        }

        public BooleanDisplayOption(String str, boolean z, AdDisplayOptionAction adDisplayOptionAction) {
            str.getClass();
            this.b = str;
            this.c = z;
            this.d = adDisplayOptionAction;
        }
    }
}
