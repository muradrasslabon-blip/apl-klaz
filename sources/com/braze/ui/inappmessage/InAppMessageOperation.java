package com.braze.ui.inappmessage;

import io.ktor.http.g0;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class InAppMessageOperation {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ InAppMessageOperation[] $VALUES;
    public static final Companion Companion;
    public static final InAppMessageOperation DISPLAY_NOW = new InAppMessageOperation("DISPLAY_NOW", 0);
    public static final InAppMessageOperation DISPLAY_LATER = new InAppMessageOperation("DISPLAY_LATER", 1);
    public static final InAppMessageOperation DISCARD = new InAppMessageOperation("DISCARD", 2);
    public static final InAppMessageOperation REENQUEUE = new InAppMessageOperation("REENQUEUE", 3);

    private static final /* synthetic */ InAppMessageOperation[] $values() {
        return new InAppMessageOperation[]{DISPLAY_NOW, DISPLAY_LATER, DISCARD, REENQUEUE};
    }

    static {
        InAppMessageOperation[] inAppMessageOperationArr$values = $values();
        $VALUES = inAppMessageOperationArr$values;
        $ENTRIES = g0.d(inAppMessageOperationArr$values);
        Companion = new Companion(null);
    }

    private InAppMessageOperation(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static InAppMessageOperation valueOf(String str) {
        return (InAppMessageOperation) Enum.valueOf(InAppMessageOperation.class, str);
    }

    public static InAppMessageOperation[] values() {
        return (InAppMessageOperation[]) $VALUES.clone();
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InAppMessageOperation fromValue(String str) {
            Object upperCase;
            Iterator<E> it = InAppMessageOperation.getEntries().iterator();
            while (true) {
                upperCase = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String strName = ((InAppMessageOperation) next).name();
                if (str != null) {
                    Locale locale = Locale.US;
                    locale.getClass();
                    upperCase = str.toUpperCase(locale);
                    upperCase.getClass();
                }
                if (n.d(strName, upperCase)) {
                    upperCase = next;
                    break;
                }
            }
            return (InAppMessageOperation) upperCase;
        }

        private Companion() {
        }
    }
}
