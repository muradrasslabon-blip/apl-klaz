package ebk.ui.custom_views.fields;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.p2;
import androidx.viewbinding.a;
import ebk.ui.custom_views.fields.base_interface.BaseStringField;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class StringField<METADATA_BINDING_TYPE extends a> extends BaseStringField<METADATA_BINDING_TYPE> {
    public View.OnClickListener p;
    public final p2 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.q = new p2(this, 1);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.p = onClickListener;
        View contentView = getContentView();
        if (contentView != null) {
            contentView.setOnFocusChangeListener(this.q);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.q = new p2(this, 1);
    }
}
