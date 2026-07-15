package ebk.martech.braze.iam.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.view.WindowInsetsCompat;
import com.braze.ui.inappmessage.views.InAppMessageHtmlView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class NoInsetHtmlInAppMessageView extends InAppMessageHtmlView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoInsetHtmlInAppMessageView(Context context) {
        this(context, null);
        context.getClass();
    }

    @Override // com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView, com.braze.ui.inappmessage.views.IInAppMessageView
    public final void applyWindowInsets(WindowInsetsCompat windowInsetsCompat) {
        windowInsetsCompat.getClass();
    }

    @Override // com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView, com.braze.ui.inappmessage.views.IInAppMessageView
    public boolean getHasAppliedWindowInsets() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoInsetHtmlInAppMessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    @Override // com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView
    public void setHasAppliedWindowInsets(boolean z) {
    }
}
