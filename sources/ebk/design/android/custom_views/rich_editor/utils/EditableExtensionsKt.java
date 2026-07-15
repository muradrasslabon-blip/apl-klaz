package ebk.design.android.custom_views.rich_editor.utils;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.LeadingMarginSpan;
import com.braze.storage.i4;
import com.braze.ui.d;
import ebk.data.remote.interceptors.b;
import ebk.design.android.custom_views.rich_editor.spans.ParagraphSpacingSpan;
import java.util.List;
import kotlin.collections.e0;
import kotlin.h;
import kotlin.jvm.internal.h0;
import kotlin.m;
import kotlin.r;
import kotlin.ranges.f;
import kotlin.sequences.j;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EditableExtensionsKt {
    private static final h LINE_SEPARATOR$delegate = new r(new b(10));

    /* JADX INFO: Access modifiers changed from: private */
    public static final char LINE_SEPARATOR_delegate$lambda$0() {
        String property = System.getProperty("line.separator");
        if (property == null) {
            return '\n';
        }
        char[] charArray = property.toCharArray();
        charArray.getClass();
        Character chValueOf = charArray.length == 0 ? null : Character.valueOf(charArray[0]);
        if (chValueOf != null) {
            return chValueOf.charValue();
        }
        return '\n';
    }

    public static final void applyParagraphSpacing(Spannable spannable, int i) {
        spannable.getClass();
        List listR = j.r(j.n(getParagraphsIndexRanges(spannable), new d(spannable, 22)));
        int size = listR.size();
        int i2 = 0;
        while (i2 < size) {
            f fVar = (f) ((m) listR.get(i2)).a;
            boolean zBooleanValue = ((Boolean) ((m) listR.get(i2)).b).booleanValue();
            i2++;
            m mVar = (m) e0.N(i2, listR);
            boolean zBooleanValue2 = mVar != null ? ((Boolean) mVar.b).booleanValue() : false;
            if (!zBooleanValue || !zBooleanValue2) {
                int i3 = fVar.b;
                int i4 = fVar.a;
                if (i3 > i4) {
                    spannable.setSpan(new ParagraphSpacingSpan(i), i4, fVar.b, 33);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m applyParagraphSpacing$lambda$0(Spannable spannable, f fVar) {
        fVar.getClass();
        Object[] spans = spannable.getSpans(fVar.a, fVar.b, LeadingMarginSpan.class);
        spans.getClass();
        return new m(fVar, Boolean.valueOf(!(spans.length == 0)));
    }

    public static final int findLineEnd(CharSequence charSequence, int i) {
        charSequence.getClass();
        while (i < charSequence.length() - 1 && !isLineSeparator(Character.valueOf(charSequence.charAt(i)))) {
            i++;
        }
        return (i >= charSequence.length() || isLineSeparator(Character.valueOf(charSequence.charAt(i)))) ? i : i + 1;
    }

    public static final int findLineLength(CharSequence charSequence, int i) {
        charSequence.getClass();
        return findLineEnd(charSequence, i) - findLineStart(charSequence, i);
    }

    public static final int findLineStart(CharSequence charSequence, int i) {
        charSequence.getClass();
        while (i > 0 && !isLineSeparator(Character.valueOf(charSequence.charAt(i - 1)))) {
            i--;
        }
        return i;
    }

    public static final char getLINE_SEPARATOR() {
        return ((Character) LINE_SEPARATOR$delegate.getValue()).charValue();
    }

    public static final kotlin.sequences.h getParagraphsIndexRanges(CharSequence charSequence) {
        charSequence.getClass();
        return j.l(new i4(28, new h0(), charSequence));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f getParagraphsIndexRanges$lambda$0(h0 h0Var, CharSequence charSequence) {
        if (h0Var.a >= charSequence.length()) {
            return null;
        }
        int iG = x.G(charSequence, getLINE_SEPARATOR(), h0Var.a, 4);
        if (iG == -1) {
            f fVar = new f(h0Var.a, charSequence.length(), 1);
            h0Var.a = charSequence.length();
            return fVar;
        }
        f fVar2 = new f(h0Var.a, iG, 1);
        h0Var.a = iG + 1;
        return fVar2;
    }

    public static final boolean isLineSeparator(Character ch) {
        return ch != null && ch.charValue() == getLINE_SEPARATOR();
    }

    public static final boolean isWordSeparator(Character ch) {
        return (ch != null && ch.charValue() == getLINE_SEPARATOR()) || (ch != null && io.ktor.utils.io.core.a.g(ch.charValue()));
    }

    public static final SpannableStringBuilder toNewBuilder(Spannable spannable) {
        spannable.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable.toString());
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            spannableStringBuilder.setSpan(obj, spannable.getSpanStart(obj), spannable.getSpanEnd(obj), spannable.getSpanFlags(obj));
        }
        return spannableStringBuilder;
    }
}
