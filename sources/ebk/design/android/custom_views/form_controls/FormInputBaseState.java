package ebk.design.android.custom_views.form_controls;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.user_profile.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class FormInputBaseState implements Parcelable {
    public static final Parcelable.Creator<FormInputBaseState> CREATOR = new w(18);
    public final Parcelable a;
    public final Parcelable b;
    public final boolean c;

    public FormInputBaseState(Parcelable parcelable, Parcelable parcelable2, boolean z) {
        this.a = parcelable;
        this.b = parcelable2;
        this.c = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeInt(this.c ? 1 : 0);
    }
}
