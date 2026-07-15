package io.ktor.http;

import com.adjust.sdk.Constants;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.wallet.WalletConstants;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements Comparable {
    public static final z c;
    public static final z d;
    public static final z e;
    public static final z f;
    public static final z g;
    public static final List h;
    public final int a;
    public final String b;

    static {
        z zVar = new z(100, "Continue");
        z zVar2 = new z(FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS, "Switching Protocols");
        z zVar3 = new z(102, "Processing");
        z zVar4 = new z(TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK, "OK");
        z zVar5 = new z(201, "Created");
        z zVar6 = new z(202, "Accepted");
        z zVar7 = new z(203, "Non-Authoritative Information");
        z zVar8 = new z(204, "No Content");
        z zVar9 = new z(205, "Reset Content");
        z zVar10 = new z(206, "Partial Content");
        z zVar11 = new z(207, "Multi-Status");
        z zVar12 = new z(300, "Multiple Choices");
        z zVar13 = new z(301, "Moved Permanently");
        c = zVar13;
        z zVar14 = new z(302, "Found");
        d = zVar14;
        z zVar15 = new z(303, "See Other");
        e = zVar15;
        z zVar16 = new z(304, "Not Modified");
        z zVar17 = new z(305, "Use Proxy");
        z zVar18 = new z(306, "Switch Proxy");
        z zVar19 = new z(307, "Temporary Redirect");
        f = zVar19;
        z zVar20 = new z(308, "Permanent Redirect");
        g = zVar20;
        List listH = kotlin.collections.w.h(zVar, zVar2, zVar3, zVar4, zVar5, zVar6, zVar7, zVar8, zVar9, zVar10, zVar11, zVar12, zVar13, zVar14, zVar15, zVar16, zVar17, zVar18, zVar19, zVar20, new z(Constants.MINIMAL_ERROR_STATUS_CODE, "Bad Request"), new z(401, "Unauthorized"), new z(WalletConstants.ERROR_CODE_SERVICE_UNAVAILABLE, "Payment Required"), new z(403, "Forbidden"), new z(WalletConstants.ERROR_CODE_INVALID_PARAMETERS, "Not Found"), new z(WalletConstants.ERROR_CODE_MERCHANT_ACCOUNT_ERROR, "Method Not Allowed"), new z(WalletConstants.ERROR_CODE_SPENDING_LIMIT_EXCEEDED, "Not Acceptable"), new z(407, "Proxy Authentication Required"), new z(408, "Request Timeout"), new z(WalletConstants.ERROR_CODE_BUYER_ACCOUNT_ERROR, "Conflict"), new z(WalletConstants.ERROR_CODE_INVALID_TRANSACTION, "Gone"), new z(WalletConstants.ERROR_CODE_AUTHENTICATION_FAILURE, "Length Required"), new z(WalletConstants.ERROR_CODE_UNSUPPORTED_API_VERSION, "Precondition Failed"), new z(WalletConstants.ERROR_CODE_UNKNOWN, "Payload Too Large"), new z(WalletConstants.ERROR_CODE_ILLEGAL_CALLER, "Request-URI Too Long"), new z(WalletConstants.ERROR_CODE_APP_LABEL_UNAVAILABLE, "Unsupported Media Type"), new z(WalletConstants.ERROR_CODE_USER_CANCELLED, "Requested Range Not Satisfiable"), new z(417, "Expectation Failed"), new z(422, "Unprocessable Entity"), new z(423, "Locked"), new z(424, "Failed Dependency"), new z(425, "Too Early"), new z(426, "Upgrade Required"), new z(429, "Too Many Requests"), new z(431, "Request Header Fields Too Large"), new z(500, "Internal Server Error"), new z(501, "Not Implemented"), new z(502, "Bad Gateway"), new z(503, "Service Unavailable"), new z(504, "Gateway Timeout"), new z(505, "HTTP Version Not Supported"), new z(506, "Variant Also Negotiates"), new z(507, "Insufficient Storage"));
        h = listH;
        int iA = kotlin.collections.o0.a(kotlin.collections.x.o(listH, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : listH) {
            linkedHashMap.put(Integer.valueOf(((z) obj).a), obj);
        }
    }

    public z(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        z zVar = (z) obj;
        zVar.getClass();
        return this.a - zVar.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && ((z) obj).a == this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return this.a + ' ' + this.b;
    }
}
