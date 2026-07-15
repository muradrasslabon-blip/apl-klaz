package ebk.design.android.custom_views.rich_editor.spans;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;
import ebk.design.android.custom_views.rich_editor.utils.EditableExtensionsKt;
import kotlin.text.z;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ParagraphSpacingSpan extends MetricAffectingSpan implements LineHeightSpan {
    private final int spacing;

    public ParagraphSpacingSpan(int i) {
        this.spacing = i;
    }

    private final boolean isLastLine(CharSequence charSequence, int i) {
        Character chT0;
        int spanEnd;
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned == null || ((spanEnd = spanned.getSpanEnd(this)) != i && spanEnd != i - 1)) {
            if (!((charSequence == null || (chT0 = z.t0(charSequence, i - 1)) == null) ? false : EditableExtensionsKt.isLineSeparator(chT0))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (!isLastLine(charSequence, i2) || fontMetricsInt == null) {
            return;
        }
        int i5 = fontMetricsInt.bottom + this.spacing;
        fontMetricsInt.bottom = i5;
        fontMetricsInt.ascent = fontMetricsInt.top;
        fontMetricsInt.descent = i5;
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        textPaint.getClass();
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
    }
}
