package com.adyen.checkout.ui.core.internal.ui.view;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpiryDateInput extends AdyenTextInputEditText {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpiryDateInput(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        b(5);
    }

    @Override // com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText
    public final void a(Editable editable) {
        String string = editable.toString();
        Pattern patternCompile = Pattern.compile("\\D");
        patternCompile.getClass();
        string.getClass();
        String strReplaceAll = patternCompile.matcher(string).replaceAll("");
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("(\\d{2})(?=\\d)");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("$1/");
        strReplaceAll2.getClass();
        if (strReplaceAll2.length() == 1) {
            try {
                Integer.parseInt(strReplaceAll2);
                if (Integer.parseInt(strReplaceAll2) > 1) {
                    strReplaceAll2 = "0".concat(strReplaceAll2);
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (!string.equals(strReplaceAll2)) {
            editable.replace(0, string.length(), strReplaceAll2);
        }
        super.a(editable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpiryDateInput(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ ExpiryDateInput(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpiryDateInput(Context context) {
        this(context, null, 6, 0);
        context.getClass();
    }
}
