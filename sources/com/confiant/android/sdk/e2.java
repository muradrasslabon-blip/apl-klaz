package com.confiant.android.sdk;

import com.adyen.checkout.components.core.Address;
import com.confiant.android.sdk.Result;
import org.json.JSONException;
import org.json.JSONStringer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e2 {
    public final Result a() throws JSONException {
        if (this instanceof a2) {
            return new Result.Success(Address.ADDRESS_NULL_PLACEHOLDER);
        }
        if (this instanceof y1) {
            return new Result.Success(String.valueOf(((y1) this).a));
        }
        if (this instanceof b2) {
            return new Result.Success(String.valueOf(((b2) this).a));
        }
        if (this instanceof d2) {
            return new Result.Success(((d2) this).a.toString());
        }
        if (this instanceof x1) {
            JSONStringer jSONStringer = new JSONStringer();
            Result resultB = b(jSONStringer);
            if (resultB instanceof Result.Success) {
                String string = jSONStringer.toString();
                string.getClass();
                return new Result.Success(string);
            }
            if (resultB instanceof Result.Failure) {
                return new Result.Failure(((Result.Failure) resultB).a);
            }
            androidx.transition.l0.r();
            return null;
        }
        if (!(this instanceof c2)) {
            androidx.transition.l0.r();
            return null;
        }
        JSONStringer jSONStringer2 = new JSONStringer();
        Result resultB2 = b(jSONStringer2);
        if (resultB2 instanceof Result.Success) {
            String string2 = jSONStringer2.toString();
            string2.getClass();
            return new Result.Success(string2);
        }
        if (resultB2 instanceof Result.Failure) {
            return new Result.Failure(((Result.Failure) resultB2).a);
        }
        androidx.transition.l0.r();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x0254 A[PHI: r8
      0x0254: PHI (r8v7 com.confiant.android.sdk.Error$ParserEncodingJSONException) = 
      (r8v4 com.confiant.android.sdk.Error$ParserEncodingJSONException)
      (r8v11 com.confiant.android.sdk.Error$ParserEncodingJSONException)
     binds: [B:317:0x03b3, B:199:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0257 A[PHI: r0
      0x0257: PHI (r0v39 com.confiant.android.sdk.Error) = (r0v15 com.confiant.android.sdk.Error), (r0v49 com.confiant.android.sdk.Error), (r0v54 com.confiant.android.sdk.Error) binds: [B:243:0x02c5, B:161:0x01db, B:198:0x0250] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.confiant.android.sdk.Result b(org.json.JSONStringer r9) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 997
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.confiant.android.sdk.e2.b(org.json.JSONStringer):com.confiant.android.sdk.Result");
    }
}
