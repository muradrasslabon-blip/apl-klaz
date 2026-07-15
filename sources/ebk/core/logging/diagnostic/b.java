package ebk.core.logging.diagnostic;

import com.adjust.sdk.AdjustFactory;
import com.adjust.sdk.ILogger;
import com.google.firebase.components.f;
import com.google.firebase.crashlytics.internal.common.o;
import com.google.firebase.crashlytics.internal.common.q;
import kotlin.r;
import timber.log.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final r a = new r(new de.kleinanzeigen.liberty.reporting.a(14));

    public final com.google.firebase.crashlytics.b a() {
        return (com.google.firebase.crashlytics.b) this.a.getValue();
    }

    public final void b(String str) {
        try {
            c.a.g("Breadcrumb set: ".concat(str), new Object[0]);
            q qVar = a().a;
            qVar.o.a.b(new o(qVar, System.currentTimeMillis() - qVar.d, str, 0));
        } catch (Exception e) {
            ILogger logger = AdjustFactory.getLogger();
            if (logger != null) {
                logger.warn(e.getMessage(), e);
            }
        }
    }

    public final void c(String str) {
        try {
            q qVar = a().a;
            qVar.o.a.b(new f(5, qVar, str));
        } catch (Exception e) {
            ILogger logger = AdjustFactory.getLogger();
            if (logger != null) {
                logger.warn(e.getMessage(), e);
            }
        }
    }

    public final void d(String str, String str2) {
        if (str2 != null) {
            try {
                q qVar = a().a;
                qVar.o.a.b(new com.confiant.android.sdk.f(qVar, str, str2, false, 8));
            } catch (Exception e) {
                ILogger logger = AdjustFactory.getLogger();
                if (logger != null) {
                    logger.warn(e.getMessage(), e);
                }
            }
        }
    }

    public final void e(boolean z) {
        String str = "isAuthenticated";
        try {
            q qVar = a().a;
            qVar.o.a.b(new com.confiant.android.sdk.f(qVar, str, Boolean.toString(z), false, 8));
        } catch (Exception e) {
            ILogger logger = AdjustFactory.getLogger();
            if (logger != null) {
                logger.warn(e.getMessage(), e);
            }
        }
    }
}
