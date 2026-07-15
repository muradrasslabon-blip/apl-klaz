package androidx.compose.ui.autofill;

import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import com.braze.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements i {
    public final androidx.compose.ui.platform.t a;
    public final n b;
    public final AutofillManager c;
    public final AutofillId d;

    public a(androidx.compose.ui.platform.t tVar, n nVar) {
        this.a = tVar;
        this.b = nVar;
        AutofillManager autofillManager = (AutofillManager) tVar.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            l1.a("Autofill service could not be located.");
            throw null;
        }
        this.c = autofillManager;
        tVar.setImportantForAutofill(1);
        s sVarD = androidx.camera.camera2.pipe.core.i.D(tVar);
        AutofillId autofillId = sVarD != null ? (AutofillId) sVarD.a : null;
        if (autofillId == null) {
            throw androidx.compose.material.c.C("Required value was null.");
        }
        this.d = autofillId;
    }
}
