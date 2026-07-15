package ebk.design.android.custom_views.rich_editor.markdown;

import io.ktor.http.g0;
import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MarkdownStyleLevel {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MarkdownStyleLevel[] $VALUES;
    public static final MarkdownStyleLevel CHAR = new MarkdownStyleLevel("CHAR", 0);
    public static final MarkdownStyleLevel LINE = new MarkdownStyleLevel("LINE", 1);

    private static final /* synthetic */ MarkdownStyleLevel[] $values() {
        return new MarkdownStyleLevel[]{CHAR, LINE};
    }

    static {
        MarkdownStyleLevel[] markdownStyleLevelArr$values = $values();
        $VALUES = markdownStyleLevelArr$values;
        $ENTRIES = g0.d(markdownStyleLevelArr$values);
    }

    private MarkdownStyleLevel(String str, int i) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static MarkdownStyleLevel valueOf(String str) {
        return (MarkdownStyleLevel) Enum.valueOf(MarkdownStyleLevel.class, str);
    }

    public static MarkdownStyleLevel[] values() {
        return (MarkdownStyleLevel[]) $VALUES.clone();
    }
}
