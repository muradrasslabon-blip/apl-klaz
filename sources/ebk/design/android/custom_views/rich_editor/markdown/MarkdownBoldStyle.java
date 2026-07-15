package ebk.design.android.custom_views.rich_editor.markdown;

import ebk.design.android.custom_views.rich_editor.spans.BoldSpan;
import kotlin.text.j;
import kotlin.text.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MarkdownBoldStyle extends MarkdownStyle<BoldSpan> {
    public MarkdownBoldStyle() {
        super(MarkdownStyleLevel.CHAR);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // ebk.design.android.custom_views.rich_editor.markdown.MarkdownStyle
    public BoldSpan createSpanFromRegexResult(j jVar) {
        jVar.getClass();
        return new BoldSpan();
    }

    @Override // ebk.design.android.custom_views.rich_editor.markdown.MarkdownStyle
    public m getMarkdownFindRegex() {
        return new m("\\*\\*([^*]*)\\*\\*");
    }

    @Override // ebk.design.android.custom_views.rich_editor.markdown.MarkdownStyle
    public String spanToMarkdown(BoldSpan boldSpan) {
        boldSpan.getClass();
        return "**";
    }
}
