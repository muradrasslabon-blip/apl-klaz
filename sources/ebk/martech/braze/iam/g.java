package ebk.martech.braze.iam;

import com.braze.models.inappmessage.IInAppMessage;
import com.braze.ui.inappmessage.InAppMessageOperation;
import com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements IInAppMessageManagerListener {
    public static final g a = new g();

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final InAppMessageOperation beforeInAppMessageDisplayed(IInAppMessage iInAppMessage) {
        iInAppMessage.getClass();
        timber.log.a aVar = timber.log.c.a;
        String str = iInAppMessage.getExtras().get("screen_name");
        if (str == null) {
            str = "<no-screen-name>";
        }
        aVar.g("UninitializedInAppMessageManagerListener.beforeInAppMessageDisplayed: %s.", str);
        return InAppMessageOperation.DISPLAY_LATER;
    }
}
