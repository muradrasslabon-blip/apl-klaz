package ebk.design.android.custom_views.form_controls;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class FormInputEditText extends TextInputEditText {
    public final boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormInputEditText(Context context) {
        super(context);
        context.getClass();
        this.a = t.s(new int[]{26, 27}, Build.VERSION.SDK_INT);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean performLongClick() {
        if (!this.a) {
            return super.performLongClick();
        }
        try {
            return super.performLongClick();
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.view.View
    public final boolean performLongClick(float f, float f2) {
        if (!this.a) {
            return super.performLongClick(f, f2);
        }
        try {
            return super.performLongClick(f, f2);
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = t.s(new int[]{26, 27}, Build.VERSION.SDK_INT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormInputEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a = t.s(new int[]{26, 27}, Build.VERSION.SDK_INT);
    }
}
