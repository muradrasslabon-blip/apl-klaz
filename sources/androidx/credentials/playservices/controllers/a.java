package androidx.credentials.playservices.controllers;

import androidx.credentials.exceptions.CreateCredentialCancellationException;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.CreateCredentialInterruptedException;
import androidx.credentials.exceptions.CreateCredentialUnknownException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialInterruptedException;
import androidx.credentials.exceptions.GetCredentialUnknownException;
import androidx.credentials.exceptions.NoCredentialException;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static CreateCredentialException a(String str, String str2) {
        return n.d(str, "CREATE_CANCELED") ? new CreateCredentialCancellationException("android.credentials.CreateCredentialException.TYPE_USER_CANCELED", str2) : n.d(str, "CREATE_INTERRUPTED") ? new CreateCredentialInterruptedException("android.credentials.CreateCredentialException.TYPE_INTERRUPTED", str2) : new CreateCredentialUnknownException("android.credentials.CreateCredentialException.TYPE_UNKNOWN", str2);
    }

    public static GetCredentialException b(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1567968963) {
                if (iHashCode != -154594663) {
                    if (iHashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new NoCredentialException("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL", str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new GetCredentialInterruptedException("android.credentials.GetCredentialException.TYPE_INTERRUPTED", str2);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new GetCredentialCancellationException("android.credentials.GetCredentialException.TYPE_USER_CANCELED", str2);
            }
        }
        return new GetCredentialUnknownException("android.credentials.GetCredentialException.TYPE_UNKNOWN", str2);
    }
}
