package com.auth0.android.provider;

import com.auth0.android.Auth0Exception;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.result.Credentials;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements com.auth0.android.callback.a {
    @Override // com.auth0.android.callback.a
    public final void a(Auth0Exception auth0Exception) {
        AuthenticationException authenticationException = (AuthenticationException) auth0Exception;
        authenticationException.getClass();
        Iterator it = i.b.iterator();
        while (it.hasNext()) {
            ((com.auth0.android.callback.a) it.next()).a(authenticationException);
        }
    }

    @Override // com.auth0.android.callback.a
    public final void onSuccess(Object obj) {
        Credentials credentials = (Credentials) obj;
        credentials.getClass();
        Iterator it = i.b.iterator();
        while (it.hasNext()) {
            ((com.auth0.android.callback.a) it.next()).onSuccess(credentials);
        }
    }
}
