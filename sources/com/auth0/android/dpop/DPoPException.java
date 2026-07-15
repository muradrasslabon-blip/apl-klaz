package com.auth0.android.dpop;

import androidx.transition.l0;
import com.auth0.android.Auth0Exception;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class DPoPException extends Auth0Exception {
    public static final DPoPException a;

    static {
        new DPoPException(b.UNSUPPORTED_ERROR, null);
        new DPoPException(b.KEY_GENERATION_ERROR, null);
        new DPoPException(b.KEY_STORE_ERROR, null);
        new DPoPException(b.SIGNING_ERROR, null);
        new DPoPException(b.UNKNOWN_ERROR, null);
        a = new DPoPException(b.MALFORMED_URL, null);
        new DPoPException(b.KEY_PAIR_NOT_FOUND, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DPoPException(b bVar, Exception exc) {
        String str;
        bVar.getClass();
        switch (c.a[bVar.ordinal()]) {
            case 1:
                str = "DPoP is not supported in versions below Android 9 (API level 28).";
                break;
            case 2:
                str = "Error generating DPoP key pair.";
                break;
            case 3:
                str = "Error while accessing the key pair in the keystore.";
                break;
            case 4:
                str = "Error while signing the DPoP proof.";
                break;
            case 5:
                str = "The url passed is an invalid URL or malformed.";
                break;
            case 6:
                str = "Key pair is not found in the keystore. Please generate a key pair first.";
                break;
            case 7:
                str = "An unknown error has occurred. Please check the error cause for more details.";
                break;
            default:
                l0.r();
                throw null;
        }
        super(str, exc);
    }
}
