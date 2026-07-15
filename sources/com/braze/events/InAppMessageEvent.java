package com.braze.events;

import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.JsonUtils;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class InAppMessageEvent {
    private final IInAppMessage inAppMessage;
    private final com.braze.triggers.actions.a triggerAction;
    private final com.braze.triggers.events.b triggerEvent;
    private final String userId;

    public InAppMessageEvent(com.braze.triggers.events.b bVar, com.braze.triggers.actions.a aVar, IInAppMessage iInAppMessage, String str) {
        bVar.getClass();
        aVar.getClass();
        iInAppMessage.getClass();
        this.triggerEvent = bVar;
        this.triggerAction = aVar;
        this.inAppMessage = iInAppMessage;
        this.userId = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InAppMessageEvent)) {
            return false;
        }
        InAppMessageEvent inAppMessageEvent = (InAppMessageEvent) obj;
        return n.d(this.triggerEvent, inAppMessageEvent.triggerEvent) && n.d(this.triggerAction, inAppMessageEvent.triggerAction) && n.d(this.inAppMessage, inAppMessageEvent.inAppMessage) && n.d(this.userId, inAppMessageEvent.userId);
    }

    public final IInAppMessage getInAppMessage() {
        return this.inAppMessage;
    }

    public final com.braze.triggers.actions.a getTriggerAction() {
        return this.triggerAction;
    }

    public final com.braze.triggers.events.b getTriggerEvent() {
        return this.triggerEvent;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = (this.inAppMessage.hashCode() + ((this.triggerAction.hashCode() + (this.triggerEvent.hashCode() * 31)) * 31)) * 31;
        String str = this.userId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return JsonUtils.getPrettyPrintedString(this.inAppMessage.forJsonPut());
    }
}
