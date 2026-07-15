package ebk.design.android.custom_views.rich_editor.markdown;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.text.j;
import kotlin.text.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MarkdownStyle<T> {
    private final MarkdownStyleLevel level;
    private final Class<T> spanClass;

    public MarkdownStyle(MarkdownStyleLevel markdownStyleLevel) {
        markdownStyleLevel.getClass();
        this.level = markdownStyleLevel;
        Type genericSuperclass = getClass().getGenericSuperclass();
        genericSuperclass.getClass();
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        type.getClass();
        this.spanClass = (Class) type;
    }

    public abstract T createSpanFromRegexResult(j jVar);

    public final MarkdownStyleLevel getLevel() {
        return this.level;
    }

    public abstract m getMarkdownFindRegex();

    public final Class<T> getSpanClass() {
        return this.spanClass;
    }

    public abstract String spanToMarkdown(T t);

    public static /* synthetic */ void getSpanClass$annotations() {
    }
}
