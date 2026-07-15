package androidx.compose.ui.text;

import android.text.Editable;
import android.text.Html;
import org.xml.sax.XMLReader;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Html.TagHandler {
    @Override // android.text.Html.TagHandler
    public final void handleTag(boolean z, String str, Editable editable, XMLReader xMLReader) {
        if (xMLReader == null || editable == null || !z || !kotlin.jvm.internal.n.d(str, "ContentHandlerReplacementTag")) {
            return;
        }
        xMLReader.setContentHandler(new j(xMLReader.getContentHandler(), editable));
    }
}
