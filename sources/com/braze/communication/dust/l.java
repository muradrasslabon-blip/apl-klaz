package com.braze.communication.dust;

import com.braze.managers.o;
import com.braze.storage.p;
import com.braze.support.ValidationUtils;
import com.braze.support.WebContentUtils;
import com.braze.ui.support.UriUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j0 b;

    public /* synthetic */ l(int i, j0 j0Var) {
        this.a = i;
        this.b = j0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        j0 j0Var = this.b;
        switch (i) {
            case 0:
                return h.a(j0Var);
            case 1:
                return h.b(j0Var);
            case 2:
                return i.a(j0Var);
            case 3:
                return i.b(j0Var);
            case 4:
                return o.a(j0Var);
            case 5:
                return p.a(j0Var);
            case 6:
                return ValidationUtils.ensureBrazeFieldLength$lambda$0(j0Var);
            case 7:
                return WebContentUtils.unpackZipIntoDirectory$lambda$10$lambda$9(j0Var);
            case 8:
                return WebContentUtils.unpackZipIntoDirectory$lambda$10$lambda$7(j0Var);
            case 9:
                return UriUtils.getQueryParameters$lambda$0(j0Var);
            default:
                return UriUtils.getQueryParameters$lambda$2(j0Var);
        }
    }
}
