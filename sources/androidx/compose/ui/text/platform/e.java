package androidx.compose.ui.text.platform;

import android.text.style.ClickableSpan;
import android.view.View;
import androidx.compose.ui.text.w;
import androidx.compose.ui.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ClickableSpan {
    public final w a;

    public e(w wVar) {
        this.a = wVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        w wVar = this.a;
        x xVarA = wVar.a();
        if (xVarA != null) {
            xVarA.a(wVar);
        }
    }
}
