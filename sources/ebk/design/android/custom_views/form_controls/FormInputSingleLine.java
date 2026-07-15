package ebk.design.android.custom_views.form_controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import com.ebay.kleinanzeigen.R;
import com.ebay.kleinanzeigen.databinding.l0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class FormInputSingleLine extends FormInputBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormInputSingleLine(Context context) {
        super(new ContextThemeWrapper(context, R.style.FormInputTheme_SingleLine));
        context.getClass();
        l0.c(LayoutInflater.from(getContext()), this);
        A(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormInputSingleLine(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.FormInputTheme_SingleLine), attributeSet);
        context.getClass();
        l0.c(LayoutInflater.from(getContext()), this);
        A(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormInputSingleLine(Context context, AttributeSet attributeSet, int i) {
        super(new ContextThemeWrapper(context, R.style.FormInputTheme_SingleLine), attributeSet, i);
        context.getClass();
        l0.c(LayoutInflater.from(getContext()), this);
        A(attributeSet);
    }
}
