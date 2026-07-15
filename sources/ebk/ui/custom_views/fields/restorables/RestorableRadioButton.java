package ebk.ui.custom_views.fields.restorables;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class RestorableRadioButton extends AppCompatRadioButton {
    public Parcelable e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestorableRadioButton(Context context) {
        super(context);
        context.getClass();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        parcelable.getClass();
        Parcelable parcelable2 = this.e;
        if (parcelable2 != null) {
            parcelable = parcelable2;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public void setRestoredInstance(Parcelable parcelable) {
        this.e = parcelable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestorableRadioButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }
}
