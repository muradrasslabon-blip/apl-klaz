package ebk.design.android.custom_views.rich_editor.markdown;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import androidx.compose.runtime.snapshots.f0;
import androidx.transition.l0;
import ebk.design.android.custom_views.rich_editor.utils.EditableExtensionsKt;
import io.ktor.http.r;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.e0;
import kotlin.collections.t0;
import kotlin.collections.w;
import kotlin.m;
import kotlin.ranges.f;
import kotlin.s;
import kotlin.sequences.j;
import kotlin.text.i;
import kotlin.text.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Markdown {
    private final List<MarkdownStyle<? extends Object>> markdownStyles;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MarkdownStyleLevel.values().length];
            try {
                iArr[MarkdownStyleLevel.CHAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MarkdownStyleLevel.LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Markdown(Context context) {
        context.getClass();
        this.markdownStyles = w.h(new MarkdownBoldStyle(), new MarkdownHeadlineStyle(context), new MarkdownBulletListStyle(context), new MarkdownBulletListStyleAsterisk(context), new MarkdownNumberedListStyle(context));
    }

    private final <T> void getSpansFromMarkdown(MarkdownStyle<T> markdownStyle, SpannableStringBuilder spannableStringBuilder, List<m> list) {
        Iterator it = new t0(j.r(kotlin.text.m.c(markdownStyle.getMarkdownFindRegex(), spannableStringBuilder))).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((f0) it).b;
            if (!listIterator.hasPrevious()) {
                return;
            }
            kotlin.text.j jVar = (kotlin.text.j) listIterator.previous();
            i iVarC = ((k) jVar).c.c(1);
            if (iVarC != null) {
                int i = iVarC.b.a;
                String str = iVarC.a;
                k kVar = (k) jVar;
                int length = kVar.c().length() - str.length();
                spannableStringBuilder.replace(kVar.b().a, kVar.b().b + 1, (CharSequence) str);
                int i2 = 0;
                for (T t : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        w.n();
                        throw null;
                    }
                    m mVar = (m) t;
                    f fVar = (f) mVar.a;
                    Object obj = mVar.b;
                    if (fVar.a > kVar.b().b) {
                        list.set(i2, new m(shift(fVar, -length), obj));
                    } else if (fVar.a >= i) {
                        list.set(i2, new m(shift(fVar, kVar.b().a - i), obj));
                    }
                    i2 = i3;
                }
                list.add(new m(new f(kVar.b().a, kVar.b().b - length, 1), markdownStyle.createSpanFromRegexResult(jVar)));
            }
        }
    }

    private final f shift(f fVar, int i) {
        return new f(fVar.a + i, fVar.b + i, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> void toMarkdownCharLevelStyle(SpannableStringBuilder spannableStringBuilder, MarkdownStyle<T> markdownStyle) {
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), markdownStyle.getSpanClass());
        spans.getClass();
        ArrayList arrayList = new ArrayList(spans.length);
        for (Object obj : spans) {
            arrayList.add(new s(Integer.valueOf(spannableStringBuilder.getSpanStart(obj)), Integer.valueOf(spannableStringBuilder.getSpanEnd(obj)), obj));
        }
        List listK0 = e0.k0(new Comparator() { // from class: ebk.design.android.custom_views.rich_editor.markdown.Markdown$toMarkdownCharLevelStyle$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return r.a((Integer) ((s) t2).a, (Integer) ((s) t).a);
            }
        }, arrayList);
        HashSet hashSet = new HashSet();
        ArrayList<s> arrayList2 = new ArrayList();
        for (T t : listK0) {
            s sVar = (s) t;
            if (hashSet.add(new m(sVar.a, sVar.b))) {
                arrayList2.add(t);
            }
        }
        for (s sVar2 : arrayList2) {
            int iIntValue = ((Number) sVar2.a).intValue();
            int iIntValue2 = ((Number) sVar2.b).intValue();
            Object obj2 = sVar2.c;
            spannableStringBuilder.removeSpan(obj2);
            spannableStringBuilder.insert(iIntValue2, (CharSequence) markdownStyle.spanToMarkdown(obj2));
            spannableStringBuilder.insert(iIntValue, (CharSequence) markdownStyle.spanToMarkdown(obj2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> void toMarkdownLineLevelStyle(SpannableStringBuilder spannableStringBuilder, MarkdownStyle<T> markdownStyle) {
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), markdownStyle.getSpanClass());
        spans.getClass();
        ArrayList arrayList = new ArrayList(spans.length);
        for (Object obj : spans) {
            arrayList.add(new m(Integer.valueOf(spannableStringBuilder.getSpanStart(obj)), obj));
        }
        for (m mVar : e0.k0(new Comparator() { // from class: ebk.design.android.custom_views.rich_editor.markdown.Markdown$toMarkdownLineLevelStyle$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return r.a((Integer) ((m) t2).a, (Integer) ((m) t).a);
            }
        }, arrayList)) {
            int iIntValue = ((Number) mVar.a).intValue();
            Object obj2 = mVar.b;
            spannableStringBuilder.removeSpan(obj2);
            spannableStringBuilder.insert(EditableExtensionsKt.findLineStart(spannableStringBuilder, iIntValue), (CharSequence) markdownStyle.spanToMarkdown(obj2));
        }
    }

    private final SpannableStringBuilder toSpannableStringBuilder(Spanned spanned) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spanned.toString());
        Iterator<T> it = this.markdownStyles.iterator();
        while (it.hasNext()) {
            Object[] spans = spanned.getSpans(0, spanned.length(), ((MarkdownStyle) it.next()).getSpanClass());
            spans.getClass();
            for (Object obj : spans) {
                spannableStringBuilder.setSpan(obj, spanned.getSpanStart(obj), spanned.getSpanEnd(obj), 33);
            }
        }
        return spannableStringBuilder;
    }

    public final String toMarkdown(Spanned spanned) {
        SpannableStringBuilder spannableStringBuilder;
        if (spanned == null || (spannableStringBuilder = toSpannableStringBuilder(spanned)) == null) {
            return "";
        }
        Iterator<T> it = this.markdownStyles.iterator();
        while (it.hasNext()) {
            MarkdownStyle markdownStyle = (MarkdownStyle) it.next();
            int i = WhenMappings.$EnumSwitchMapping$0[markdownStyle.getLevel().ordinal()];
            if (i == 1) {
                toMarkdownCharLevelStyle(spannableStringBuilder, markdownStyle);
            } else {
                if (i != 2) {
                    l0.r();
                    return null;
                }
                toMarkdownLineLevelStyle(spannableStringBuilder, markdownStyle);
            }
        }
        String string = spannableStringBuilder.toString();
        string.getClass();
        return string;
    }

    public final Spanned toSpanned(String str) {
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        ArrayList<m> arrayList = new ArrayList();
        Iterator<T> it = this.markdownStyles.iterator();
        while (it.hasNext()) {
            getSpansFromMarkdown((MarkdownStyle) it.next(), spannableStringBuilder, arrayList);
        }
        for (m mVar : arrayList) {
            f fVar = (f) mVar.a;
            spannableStringBuilder.setSpan(mVar.b, fVar.a, fVar.b + 1, 33);
        }
        return spannableStringBuilder;
    }
}
