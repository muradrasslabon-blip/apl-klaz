package ebk.ui.custom_views.password_security;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.ebay.kleinanzeigen.R;
import com.ebay.kleinanzeigen.databinding.e0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PasswordSecurityWidget extends FrameLayout {
    public final int a;
    public final Drawable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordSecurityWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        e0 e0VarB = e0.b(LayoutInflater.from(context), this);
        this.a = context.getColor(R.color.kds_sema_color_on_surface);
        context.getColor(R.color.kds_sema_color_on_surface_nonessential);
        context.getColor(R.color.kds_sema_color_critical);
        this.b = context.getDrawable(R.drawable.ic_16_filled_bullet_dot);
        context.getDrawable(R.drawable.ic_16_line_checkmark);
        context.getDrawable(R.drawable.ic_16_line_dismiss);
        a((TextView) e0VarB.b);
        a((TextView) e0VarB.g);
        a((TextView) e0VarB.c);
        a((TextView) e0VarB.f);
        a((TextView) e0VarB.d);
    }

    public final void a(TextView textView) {
        textView.setCompoundDrawablesWithIntrinsicBounds(this.b, (Drawable) null, (Drawable) null, (Drawable) null);
        int i = this.a;
        textView.setTextColor(i);
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(i));
    }

    public final void setOnLinkClickedListener(Function1 function1) {
        function1.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PasswordSecurityWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PasswordSecurityWidget(Context context) {
        this(context, null, 6, 0);
        context.getClass();
    }

    public /* synthetic */ PasswordSecurityWidget(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
