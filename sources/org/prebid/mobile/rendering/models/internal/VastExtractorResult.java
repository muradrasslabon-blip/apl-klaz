package org.prebid.mobile.rendering.models.internal;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;
import org.prebid.mobile.api.exceptions.AdException;
import org.prebid.mobile.rendering.parser.AdResponseParserBase;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class VastExtractorResult {
    public final String a = String.valueOf(new Random().nextInt(Api.BaseClientBuilder.API_PRIORITY_OTHER));
    public final AdException b;
    public final AdResponseParserBase[] c;

    public VastExtractorResult(AdResponseParserBase[] adResponseParserBaseArr) {
        this.c = adResponseParserBaseArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            String str = ((VastExtractorResult) obj).a;
            String str2 = this.a;
            if (str2 != null) {
                return str2.equals(str);
            }
            if (str == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        AdException adException = this.b;
        return Arrays.hashCode(this.c) + ((iHashCode + (adException != null ? Objects.hashCode(adException.a) : 0)) * 31);
    }

    public VastExtractorResult(AdException adException) {
        this.b = adException;
    }
}
