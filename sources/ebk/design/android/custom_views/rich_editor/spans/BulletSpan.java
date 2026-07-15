package ebk.design.android.custom_views.rich_editor.spans;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import com.ebay.kleinanzeigen.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class BulletSpan implements LeadingMarginSpan {
    public static final Companion Companion = new Companion(null);
    private static final float VERTICAL_MARGIN_MULTIPLIER = 0.33f;
    private final Context context;
    private final h drawMargin$delegate;
    private final h gapMargin$delegate;
    private final h leadingMargin$delegate;
    private final h radius$delegate;

    public BulletSpan(Context context) {
        context.getClass();
        this.context = context;
        final int i = 0;
        this.leadingMargin$delegate = new r(new Function0(this) { // from class: ebk.design.android.custom_views.rich_editor.spans.a
            public final /* synthetic */ BulletSpan b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fLeadingMargin_delegate$lambda$0;
                int i2 = i;
                BulletSpan bulletSpan = this.b;
                switch (i2) {
                    case 0:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.leadingMargin_delegate$lambda$0(bulletSpan);
                        break;
                    case 1:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.gapMargin_delegate$lambda$0(bulletSpan);
                        break;
                    case 2:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.radius_delegate$lambda$0(bulletSpan);
                        break;
                    default:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.drawMargin_delegate$lambda$0(bulletSpan);
                        break;
                }
                return Float.valueOf(fLeadingMargin_delegate$lambda$0);
            }
        });
        final int i2 = 1;
        this.gapMargin$delegate = new r(new Function0(this) { // from class: ebk.design.android.custom_views.rich_editor.spans.a
            public final /* synthetic */ BulletSpan b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fLeadingMargin_delegate$lambda$0;
                int i22 = i2;
                BulletSpan bulletSpan = this.b;
                switch (i22) {
                    case 0:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.leadingMargin_delegate$lambda$0(bulletSpan);
                        break;
                    case 1:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.gapMargin_delegate$lambda$0(bulletSpan);
                        break;
                    case 2:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.radius_delegate$lambda$0(bulletSpan);
                        break;
                    default:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.drawMargin_delegate$lambda$0(bulletSpan);
                        break;
                }
                return Float.valueOf(fLeadingMargin_delegate$lambda$0);
            }
        });
        final int i3 = 2;
        this.radius$delegate = new r(new Function0(this) { // from class: ebk.design.android.custom_views.rich_editor.spans.a
            public final /* synthetic */ BulletSpan b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fLeadingMargin_delegate$lambda$0;
                int i22 = i3;
                BulletSpan bulletSpan = this.b;
                switch (i22) {
                    case 0:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.leadingMargin_delegate$lambda$0(bulletSpan);
                        break;
                    case 1:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.gapMargin_delegate$lambda$0(bulletSpan);
                        break;
                    case 2:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.radius_delegate$lambda$0(bulletSpan);
                        break;
                    default:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.drawMargin_delegate$lambda$0(bulletSpan);
                        break;
                }
                return Float.valueOf(fLeadingMargin_delegate$lambda$0);
            }
        });
        final int i4 = 3;
        this.drawMargin$delegate = new r(new Function0(this) { // from class: ebk.design.android.custom_views.rich_editor.spans.a
            public final /* synthetic */ BulletSpan b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float fLeadingMargin_delegate$lambda$0;
                int i22 = i4;
                BulletSpan bulletSpan = this.b;
                switch (i22) {
                    case 0:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.leadingMargin_delegate$lambda$0(bulletSpan);
                        break;
                    case 1:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.gapMargin_delegate$lambda$0(bulletSpan);
                        break;
                    case 2:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.radius_delegate$lambda$0(bulletSpan);
                        break;
                    default:
                        fLeadingMargin_delegate$lambda$0 = BulletSpan.drawMargin_delegate$lambda$0(bulletSpan);
                        break;
                }
                return Float.valueOf(fLeadingMargin_delegate$lambda$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float drawMargin_delegate$lambda$0(BulletSpan bulletSpan) {
        return (bulletSpan.getLeadingMargin() - bulletSpan.getGapMargin()) - bulletSpan.getRadius();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float gapMargin_delegate$lambda$0(BulletSpan bulletSpan) {
        return bulletSpan.context.getResources().getDimension(R.dimen.rich_text_editor_list_item_bullet_gap_margin);
    }

    private final float getDrawMargin() {
        return ((Number) this.drawMargin$delegate.getValue()).floatValue();
    }

    private final float getGapMargin() {
        return ((Number) this.gapMargin$delegate.getValue()).floatValue();
    }

    private final float getLeadingMargin() {
        return ((Number) this.leadingMargin$delegate.getValue()).floatValue();
    }

    private final float getRadius() {
        return ((Number) this.radius$delegate.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float leadingMargin_delegate$lambda$0(BulletSpan bulletSpan) {
        return bulletSpan.context.getResources().getDimension(R.dimen.rich_text_editor_list_item_total_lead_margin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float radius_delegate$lambda$0(BulletSpan bulletSpan) {
        return bulletSpan.context.getResources().getDimension(R.dimen.rich_text_editor_list_item_bullet_radius);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        canvas.getClass();
        paint.getClass();
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned != null && spanned.getSpanStart(this) == i6) {
            Paint.Style style = paint.getStyle();
            paint.setStyle(Paint.Style.FILL);
            float drawMargin = i + getDrawMargin();
            float f = i4;
            TextPaint textPaint = paint instanceof TextPaint ? (TextPaint) paint : null;
            canvas.drawCircle(drawMargin, f - ((textPaint != null ? textPaint.getTextSize() : BitmapDescriptorFactory.HUE_RED) * VERTICAL_MARGIN_MULTIPLIER), getRadius(), paint);
            paint.setStyle(style);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return (int) getLeadingMargin();
    }
}
