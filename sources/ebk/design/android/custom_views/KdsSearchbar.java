package ebk.design.android.custom_views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.ebay.kleinanzeigen.databinding.d0;
import com.google.pay.button.e;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class KdsSearchbar extends FrameLayout {
    public static final /* synthetic */ int d = 0;
    public final d0 a;
    public boolean b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KdsSearchbar(Context context) {
        super(context);
        context.getClass();
        this.a = d0.a(LayoutInflater.from(getContext()), this);
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, ebk.design.android.a.e, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        String string = typedArrayObtainStyledAttributes.getString(0);
        if (string == null) {
            string = "";
        }
        setHint(string);
        this.b = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.c = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r5 = this;
            com.ebay.kleinanzeigen.databinding.d0 r0 = r5.a
            android.widget.ImageView r1 = r0.c
            boolean r2 = r5.b
            r3 = 8
            r4 = 0
            if (r2 == 0) goto L1c
            android.widget.TextView r2 = r0.e
            java.lang.CharSequence r2 = r2.getText()
            r2.getClass()
            int r2 = r2.length()
            if (r2 <= 0) goto L1c
            r2 = r4
            goto L1d
        L1c:
            r2 = r3
        L1d:
            r1.setVisibility(r2)
            android.widget.ImageView r0 = r0.d
            boolean r5 = r5.c
            if (r5 == 0) goto L27
            r3 = r4
        L27:
            r0.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.design.android.custom_views.KdsSearchbar.b():void");
    }

    public final void setHint(CharSequence charSequence) {
        charSequence.getClass();
        this.a.e.setHint(charSequence);
    }

    public final void setOnClearClickListener(Function0 function0) {
        function0.getClass();
        this.a.c.setOnClickListener(new e(8, function0));
    }

    public final void setOnLocationClickListener(Function0 function0) {
        function0.getClass();
        this.a.d.setOnClickListener(new e(7, function0));
    }

    public final void setOnSearchBarClickListener(Function0 function0) {
        function0.getClass();
        this.a.e.setOnClickListener(new e(9, function0));
    }

    public final void setText(CharSequence charSequence) {
        charSequence.getClass();
        this.a.e.setText(charSequence);
        b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KdsSearchbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = d0.a(LayoutInflater.from(getContext()), this);
        a(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KdsSearchbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a = d0.a(LayoutInflater.from(getContext()), this);
        a(attributeSet);
    }
}
