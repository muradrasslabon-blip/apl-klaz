package ebk.design.android.custom_views.rich_editor.spans;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import com.ebay.kleinanzeigen.R;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class NumberSpan implements LeadingMarginSpan {
    private final Context context;
    private final h gapMargin$delegate;
    private final h leadingMargin$delegate;
    private final int number;
    private final h textDrawMargin$delegate;

    public NumberSpan(Context context, int i) {
        context.getClass();
        this.context = context;
        this.number = i;
        final int i2 = 0;
        this.leadingMargin$delegate = new r(new Function0(this) { // from class: ebk.design.android.custom_views.rich_editor.spans.b
            public final /* synthetic */ NumberSpan b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iLeadingMargin_delegate$lambda$0;
                int i3 = i2;
                NumberSpan numberSpan = this.b;
                switch (i3) {
                    case 0:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.leadingMargin_delegate$lambda$0(numberSpan);
                        break;
                    case 1:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.gapMargin_delegate$lambda$0(numberSpan);
                        break;
                    default:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.textDrawMargin_delegate$lambda$0(numberSpan);
                        break;
                }
                return Integer.valueOf(iLeadingMargin_delegate$lambda$0);
            }
        });
        final int i3 = 1;
        this.gapMargin$delegate = new r(new Function0(this) { // from class: ebk.design.android.custom_views.rich_editor.spans.b
            public final /* synthetic */ NumberSpan b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iLeadingMargin_delegate$lambda$0;
                int i32 = i3;
                NumberSpan numberSpan = this.b;
                switch (i32) {
                    case 0:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.leadingMargin_delegate$lambda$0(numberSpan);
                        break;
                    case 1:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.gapMargin_delegate$lambda$0(numberSpan);
                        break;
                    default:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.textDrawMargin_delegate$lambda$0(numberSpan);
                        break;
                }
                return Integer.valueOf(iLeadingMargin_delegate$lambda$0);
            }
        });
        final int i4 = 2;
        this.textDrawMargin$delegate = new r(new Function0(this) { // from class: ebk.design.android.custom_views.rich_editor.spans.b
            public final /* synthetic */ NumberSpan b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iLeadingMargin_delegate$lambda$0;
                int i32 = i4;
                NumberSpan numberSpan = this.b;
                switch (i32) {
                    case 0:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.leadingMargin_delegate$lambda$0(numberSpan);
                        break;
                    case 1:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.gapMargin_delegate$lambda$0(numberSpan);
                        break;
                    default:
                        iLeadingMargin_delegate$lambda$0 = NumberSpan.textDrawMargin_delegate$lambda$0(numberSpan);
                        break;
                }
                return Integer.valueOf(iLeadingMargin_delegate$lambda$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int gapMargin_delegate$lambda$0(NumberSpan numberSpan) {
        return numberSpan.context.getResources().getDimensionPixelSize(R.dimen.rich_text_editor_list_item_numbered_gap_margin);
    }

    private final int getGapMargin() {
        return ((Number) this.gapMargin$delegate.getValue()).intValue();
    }

    private final int getLeadingMargin() {
        return ((Number) this.leadingMargin$delegate.getValue()).intValue();
    }

    private final int getTextDrawMargin() {
        return ((Number) this.textDrawMargin$delegate.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int leadingMargin_delegate$lambda$0(NumberSpan numberSpan) {
        return numberSpan.context.getResources().getDimensionPixelSize(R.dimen.rich_text_editor_list_item_total_lead_margin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int textDrawMargin_delegate$lambda$0(NumberSpan numberSpan) {
        return numberSpan.getLeadingMargin() - numberSpan.getGapMargin();
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        canvas.getClass();
        paint.getClass();
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned != null && spanned.getSpanStart(this) == i6) {
            Paint.Style style = paint.getStyle();
            Paint.Align textAlign = paint.getTextAlign();
            paint.setStyle(Paint.Style.FILL);
            paint.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(this.number + ".", i + getTextDrawMargin(), i4, paint);
            paint.setStyle(style);
            paint.setTextAlign(textAlign);
        }
    }

    public final int getNumber() {
        return this.number;
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return getLeadingMargin();
    }
}
