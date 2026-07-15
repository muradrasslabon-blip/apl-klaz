package com.braze.enums;

import androidx.appcompat.app.s;
import androidx.navigation.internal.j;
import com.braze.support.BrazeLogger;
import io.ktor.http.g0;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class DelayedInitializationAnalyticsBehavior {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ DelayedInitializationAnalyticsBehavior[] $VALUES;
    public static final Companion Companion;
    public static final DelayedInitializationAnalyticsBehavior DROP = new DelayedInitializationAnalyticsBehavior("DROP", 0, "DROP");
    public static final DelayedInitializationAnalyticsBehavior QUEUE = new DelayedInitializationAnalyticsBehavior("QUEUE", 1, "QUEUE");
    private final String value;

    private static final /* synthetic */ DelayedInitializationAnalyticsBehavior[] $values() {
        return new DelayedInitializationAnalyticsBehavior[]{DROP, QUEUE};
    }

    static {
        DelayedInitializationAnalyticsBehavior[] delayedInitializationAnalyticsBehaviorArr$values = $values();
        $VALUES = delayedInitializationAnalyticsBehaviorArr$values;
        $ENTRIES = g0.d(delayedInitializationAnalyticsBehaviorArr$values);
        Companion = new Companion(null);
    }

    private DelayedInitializationAnalyticsBehavior(String str, int i, String str2) {
        this.value = str2;
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static DelayedInitializationAnalyticsBehavior valueOf(String str) {
        return (DelayedInitializationAnalyticsBehavior) Enum.valueOf(DelayedInitializationAnalyticsBehavior.class, str);
    }

    public static DelayedInitializationAnalyticsBehavior[] values() {
        return (DelayedInitializationAnalyticsBehavior[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String fromString$lambda$1(String str) {
            return s.s("No DelayedInitializationAnalyticsBehavior with value ", str, ". Defaulting to QUEUE");
        }

        public final DelayedInitializationAnalyticsBehavior fromString(String str) {
            if (str == null) {
                return DelayedInitializationAnalyticsBehavior.QUEUE;
            }
            Locale locale = Locale.US;
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            Iterator<E> it = DelayedInitializationAnalyticsBehavior.getEntries().iterator();
            Object obj = null;
            boolean z = false;
            Object obj2 = null;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (n.d(((DelayedInitializationAnalyticsBehavior) next).getValue(), upperCase)) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj2 = next;
                    }
                } else if (z) {
                    obj = obj2;
                }
            }
            DelayedInitializationAnalyticsBehavior delayedInitializationAnalyticsBehavior = (DelayedInitializationAnalyticsBehavior) obj;
            if (delayedInitializationAnalyticsBehavior != null) {
                return delayedInitializationAnalyticsBehavior;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, (Function0) new j(str, 9), 6, (Object) null);
            return DelayedInitializationAnalyticsBehavior.QUEUE;
        }

        private Companion() {
        }
    }
}
