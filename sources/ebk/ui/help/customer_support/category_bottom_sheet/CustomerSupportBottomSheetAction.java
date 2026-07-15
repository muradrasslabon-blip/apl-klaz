package ebk.ui.help.customer_support.category_bottom_sheet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class CustomerSupportBottomSheetAction implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ActionCancelReasonCategories extends CustomerSupportBottomSheetAction {
        public static final Parcelable.Creator<ActionCancelReasonCategories> CREATOR = new e();
        public final String a;
        public final String b;
        public final String c;

        public ActionCancelReasonCategories(String str, String str2, String str3) {
            str2.getClass();
            str3.getClass();
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActionCancelReasonCategories)) {
                return false;
            }
            ActionCancelReasonCategories actionCancelReasonCategories = (ActionCancelReasonCategories) obj;
            return n.d(this.a, actionCancelReasonCategories.a) && n.d(this.b, actionCancelReasonCategories.b) && n.d(this.c, actionCancelReasonCategories.c);
        }

        public final int hashCode() {
            String str = this.a;
            return this.c.hashCode() + g1.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        }

        public final String toString() {
            return b0.d(this.c, ")", g1.w("ActionCancelReasonCategories(selected=", this.a, ", parentCategory=", this.b, ", parentSubCategory="));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeString(this.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ActionCategories extends CustomerSupportBottomSheetAction {
        public static final Parcelable.Creator<ActionCategories> CREATOR = new f();
        public final String a;

        public ActionCategories(String str) {
            this.a = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionCategories) && n.d(this.a, ((ActionCategories) obj).a);
        }

        public final int hashCode() {
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return s.s("ActionCategories(selected=", this.a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ActionSubCategories extends CustomerSupportBottomSheetAction {
        public static final Parcelable.Creator<ActionSubCategories> CREATOR = new g();
        public final String a;
        public final String b;

        public ActionSubCategories(String str, String str2) {
            str2.getClass();
            this.a = str;
            this.b = str2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActionSubCategories)) {
                return false;
            }
            ActionSubCategories actionSubCategories = (ActionSubCategories) obj;
            return n.d(this.a, actionSubCategories.a) && n.d(this.b, actionSubCategories.b);
        }

        public final int hashCode() {
            String str = this.a;
            return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public final String toString() {
            return androidx.compose.material.c.i("ActionSubCategories(selected=", this.a, ", parentCategory=", this.b, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            parcel.writeString(this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ActionTypes extends CustomerSupportBottomSheetAction {
        public static final Parcelable.Creator<ActionTypes> CREATOR = new h();
        public final String a;

        public ActionTypes(String str) {
            this.a = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionTypes) && n.d(this.a, ((ActionTypes) obj).a);
        }

        public final int hashCode() {
            String str = this.a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return s.s("ActionTypes(selected=", this.a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
        }
    }
}
