package ebk.ui.msgbox.conversations.entities.view;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final boolean a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final boolean k;
    public final boolean l;

    public d(int i, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = (i & 1) == 0;
        boolean z6 = (i & 4) == 0;
        boolean z7 = (i & 8) == 0;
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        z3 = (i & 64) != 0 ? false : z3;
        z4 = (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? false : z4;
        boolean z8 = (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0;
        str2 = (i & 512) != 0 ? "" : str2;
        boolean z9 = (i & UserVerificationMethods.USER_VERIFY_ALL) == 0;
        boolean z10 = (i & APSEvent.EXCEPTION_LOG_SIZE) == 0;
        this.a = z5;
        this.b = str;
        this.c = z6;
        this.d = z7;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z8;
        this.j = str2;
        this.k = z9;
        this.l = z10;
    }
}
