package ebk.design.android.custom_views.form_controls.select_field_view;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import ebk.data.entities.models.user_profile.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class FormSelectFieldViewState extends View.BaseSavedState implements Parcelable {
    public static final Parcelable.Creator<FormSelectFieldViewState> CREATOR = new w(19);
    public final Parcelable a;
    public final String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormSelectFieldViewState(Parcelable parcelable, String str) {
        super(parcelable);
        str.getClass();
        this.a = parcelable;
        this.b = str;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
    }
}
