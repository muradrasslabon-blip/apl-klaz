package ebk.data.services.user_account;

import android.content.SharedPreferences;
import de.kleinanzeigen.imagepicker.editor.composables.i;
import ebk.data.entities.models.auth.e;
import ebk.data.entities.models.auth.f;
import ebk.data.entities.models.user_profile.UserProfile;
import ebk.data.local.datastore.w;
import java.util.Observable;
import kotlin.c0;
import kotlin.h;
import kotlin.jvm.internal.n;
import kotlinx.coroutines.flow.o;
import kotlinx.coroutines.flow.u1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Observable implements c {
    public final ebk.data.local.shared_prefs.c a;
    public final h b;
    public final u1 c;
    public final u1 d;

    public b(ebk.data.local.shared_prefs.c cVar, h hVar) {
        f fVarH;
        this.a = cVar;
        this.b = hVar;
        try {
            fVarH = cVar.h();
        } catch (Exception unused) {
            fVarH = null;
        }
        u1 u1VarC = o.c(fVarH == null ? e.c : fVarH);
        this.c = u1VarC;
        this.d = u1VarC;
    }

    public final f a() {
        return (f) this.c.getValue();
    }

    public final boolean b() {
        return !n.d(a(), e.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        if (r7 == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.jvm.internal.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ebk.data.services.user_account.a
            if (r0 == 0) goto L13
            r0 = r7
            ebk.data.services.user_account.a r0 = (ebk.data.services.user_account.a) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ebk.data.services.user_account.a r0 = new ebk.data.services.user_account.a
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.k
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.m
            kotlin.c0 r3 = kotlin.c0.a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2c
            kotlin.p.n(r7)
            goto L65
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r6)
            r6 = 0
            return r6
        L33:
            kotlin.p.n(r7)
            kotlin.o r7 = (kotlin.o) r7
            java.lang.Object r7 = r7.a
            goto L4f
        L3b:
            kotlin.p.n(r7)
            kotlin.h r7 = r6.b
            java.lang.Object r7 = r7.getValue()
            ebk.data.repository.user_profile.f r7 = (ebk.data.repository.user_profile.f) r7
            r0.m = r5
            java.lang.Object r7 = r7.e(r0)
            if (r7 != r1) goto L4f
            goto L64
        L4f:
            boolean r2 = r7 instanceof kotlin.n
            if (r2 != 0) goto L7a
            r2 = r7
            ebk.data.entities.models.user_profile.UserProfile r2 = (ebk.data.entities.models.user_profile.UserProfile) r2
            r0.j = r7
            r0.m = r4
            java.lang.Object r7 = r6.e(r2, r0)
            if (r7 != r1) goto L61
            goto L62
        L61:
            r7 = r3
        L62:
            if (r7 != r1) goto L65
        L64:
            return r1
        L65:
            kotlinx.coroutines.flow.u1 r7 = r6.c
            java.lang.Object r0 = r7.getValue()
            r1 = r0
            ebk.data.entities.models.auth.f r1 = (ebk.data.entities.models.auth.f) r1
            ebk.data.local.shared_prefs.c r1 = r6.a
            ebk.data.entities.models.auth.f r1 = r1.h()
            boolean r7 = r7.h(r0, r1)
            if (r7 == 0) goto L65
        L7a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.services.user_account.b.c(kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    public final void d(f fVar) {
        u1 u1Var;
        Object value;
        fVar.getClass();
        do {
            u1Var = this.c;
            value = u1Var.getValue();
        } while (!u1Var.h(value, fVar));
        ebk.data.local.shared_prefs.c cVar = this.a;
        cVar.getClass();
        try {
            String strB = fVar.b();
            SharedPreferences sharedPreferencesC = cVar.c();
            sharedPreferencesC.getClass();
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            editorEdit.putString("AUTH_USER_ID", strB);
            editorEdit.apply();
            String strA = fVar.a();
            SharedPreferences sharedPreferencesC2 = cVar.c();
            sharedPreferencesC2.getClass();
            SharedPreferences.Editor editorEdit2 = sharedPreferencesC2.edit();
            editorEdit2.putString("AUTH_USER_EMAIL", strA);
            editorEdit2.apply();
        } catch (Exception e) {
            timber.log.c.a.d(e);
        }
    }

    public final Object e(UserProfile userProfile, kotlin.coroutines.jvm.internal.c cVar) {
        Object objL;
        ebk.data.repository.user_profile.f fVar = (ebk.data.repository.user_profile.f) this.b.getValue();
        boolean zB = ((b) fVar.a).b();
        c0 c0Var = c0.a;
        if (!zB || userProfile == null || (objL = ((w) fVar.b).l(userProfile, cVar)) != kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED) {
            objL = c0Var;
        }
        return objL == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objL : c0Var;
    }

    public final void f(String str) {
        if (str != null) {
            ebk.data.local.shared_prefs.c cVar = this.a;
            String strQ = i.q(cVar, "key_fcm_id", "");
            if (str.equals(strQ != null ? strQ : "")) {
                return;
            }
            cVar.getClass();
            SharedPreferences sharedPreferencesC = cVar.c();
            sharedPreferencesC.getClass();
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            editorEdit.putString("key_fcm_id", str);
            editorEdit.apply();
        }
    }

    @Override // java.util.Observable
    public final void notifyObservers(Object obj) {
        obj.getClass();
        setChanged();
        super.notifyObservers(obj);
        clearChanged();
    }
}
