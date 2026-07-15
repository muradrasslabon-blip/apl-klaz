package com.braze.ui.inappmessage.listeners;

import android.view.View;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.MessageButton;
import com.braze.ui.inappmessage.InAppMessageOperation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IInAppMessageManagerListener {
    default void afterInAppMessageViewClosed(IInAppMessage iInAppMessage) {
        iInAppMessage.getClass();
    }

    default void afterInAppMessageViewOpened(View view, IInAppMessage iInAppMessage) {
        view.getClass();
        iInAppMessage.getClass();
    }

    InAppMessageOperation beforeInAppMessageDisplayed(IInAppMessage iInAppMessage);

    default void beforeInAppMessageViewClosed(View view, IInAppMessage iInAppMessage) {
        view.getClass();
        iInAppMessage.getClass();
    }

    default void beforeInAppMessageViewOpened(View view, IInAppMessage iInAppMessage) {
        view.getClass();
        iInAppMessage.getClass();
    }

    default boolean onInAppMessageButtonClicked(IInAppMessage iInAppMessage, MessageButton messageButton) {
        iInAppMessage.getClass();
        messageButton.getClass();
        return false;
    }

    default boolean onInAppMessageClicked(IInAppMessage iInAppMessage) {
        iInAppMessage.getClass();
        return false;
    }

    default void onInAppMessageDismissed(IInAppMessage iInAppMessage) {
        iInAppMessage.getClass();
    }
}
