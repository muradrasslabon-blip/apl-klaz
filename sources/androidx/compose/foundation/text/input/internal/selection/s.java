package androidx.compose.foundation.text.input.internal.selection;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s extends kotlin.jvm.internal.k implements Function2 {
    public static final s a = new s(2, androidx.compose.foundation.text.input.c.class, "contentEquals", "contentEquals(Ljava/lang/CharSequence;)Z", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(kotlin.text.w.o(((androidx.compose.foundation.text.input.c) obj).c, (CharSequence) obj2));
    }
}
