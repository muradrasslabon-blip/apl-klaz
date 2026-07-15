package com.adyen.checkout.ui.core.internal.ui.view;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import com.ebay.kleinanzeigen.R;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class AdyenTextInputEditText extends TextInputEditText {
    public o a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdyenTextInputEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i == 0 ? R.attr.editTextStyle : i);
        context.getClass();
        addTextChangedListener(getTextWatcher());
    }

    private final TextWatcher getTextWatcher() {
        return new p(this);
    }

    public void a(Editable editable) {
        o oVar;
        if (!isEnabled() || (oVar = this.a) == null) {
            return;
        }
        oVar.c(editable);
    }

    public final void b(int i) {
        if (i != -1) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        }
    }

    public String getRawValue() {
        String string;
        Editable text = getText();
        return (text == null || (string = text.toString()) == null) ? "" : string;
    }

    public final void setOnChangeListener(o oVar) {
        this.a = oVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdyenTextInputEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ AdyenTextInputEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdyenTextInputEditText(Context context) {
        this(context, null, 6, 0);
        context.getClass();
    }
}
