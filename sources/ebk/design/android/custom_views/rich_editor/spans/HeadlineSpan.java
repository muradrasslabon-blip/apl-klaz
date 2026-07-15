package ebk.design.android.custom_views.rich_editor.spans;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TextAppearanceSpan;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class HeadlineSpan extends TextAppearanceSpan {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadlineSpan(Context context) {
        super(context, R.style.Text_Title_4);
        context.getClass();
    }

    @Override // android.text.style.TextAppearanceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Typeface typeface;
        super.updateDrawState(textPaint);
        if (textPaint == null || (typeface = textPaint.getTypeface()) == null) {
            return;
        }
        textPaint.setTypeface(Typeface.create(typeface, 1));
    }
}
