package ebk.design.android.custom_views.rich_editor.markdown;

import android.content.Context;
import ebk.design.android.custom_views.rich_editor.spans.HeadlineSpan;
import kotlin.text.j;
import kotlin.text.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MarkdownHeadlineStyle extends MarkdownStyle<HeadlineSpan> {
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownHeadlineStyle(Context context) {
        super(MarkdownStyleLevel.LINE);
        context.getClass();
        this.context = context;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // ebk.design.android.custom_views.rich_editor.markdown.MarkdownStyle
    public HeadlineSpan createSpanFromRegexResult(j jVar) {
        jVar.getClass();
        return new HeadlineSpan(this.context);
    }

    @Override // ebk.design.android.custom_views.rich_editor.markdown.MarkdownStyle
    public m getMarkdownFindRegex() {
        return new m("(?m)^#\\s(.*)");
    }

    @Override // ebk.design.android.custom_views.rich_editor.markdown.MarkdownStyle
    public String spanToMarkdown(HeadlineSpan headlineSpan) {
        headlineSpan.getClass();
        return "# ";
    }
}
