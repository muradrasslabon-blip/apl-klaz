package com.lexisnexisrisk.threatmetrix;

import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import tnFwLsIKi.AptETI;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class TMXStatusCode {
    public static int XZB = 1809;
    public static int hkQ = 4553;
    private final String ViWPj;
    private final String vUSYm;
    public static final TMXStatusCode TMX_NotYet = new TMXStatusCode("TMX_NotYet".intern(), 0, "Not Yet".intern(), "TMXProfile request has started successfully but has not completed".intern());
    public static final TMXStatusCode TMX_OK = new TMXStatusCode("TMX_OK".intern(), 1, "Okay".intern(), "Completed, No errors".intern());
    public static final TMXStatusCode TMX_Connection_Error = new TMXStatusCode("TMX_Connection_Error".intern(), 2, "Connection Error".intern(), "There was a connection issue, profiling aborted".intern());
    public static final TMXStatusCode TMX_HostNotFound_Error = new TMXStatusCode("TMX_HostNotFound_Error".intern(), 3, "Host Not Found".intern(), "Unable to resolve the host name".intern());
    public static final TMXStatusCode TMX_NetworkTimeout_Error = new TMXStatusCode("TMX_NetworkTimeout_Error".intern(), 4, "Network Timeout".intern(), "Communications layer timed out".intern());
    public static final TMXStatusCode TMX_Internal_Error = new TMXStatusCode("TMX_Internal_Error".intern(), 5, "Internal Error".intern(), "Internal Error, profiling incomplete or interrupted".intern());
    public static final TMXStatusCode TMX_HostVerification_Error = new TMXStatusCode("TMX_HostVerification_Error".intern(), 6, "Host Verification Error".intern(), "Certificate verification failure! Potential MITM attack".intern());
    public static final TMXStatusCode TMX_Interrupted_Error = new TMXStatusCode("TMX_Interrupted_Error".intern(), 7, "Interrupted".intern(), "Request was cancelled".intern());
    public static final TMXStatusCode TMX_ConfigurationError = new TMXStatusCode("TMX_ConfigurationError".intern(), 8, "Configuration Error".intern(), "Failed to retrieve configuration from server".intern());
    public static final TMXStatusCode TMX_PartialProfile = new TMXStatusCode("TMX_PartialProfile".intern(), ((AptETI.WATvjz.pVaSYV >>> 8) & 255) ^ 41, "Partial TMXProfile".intern(), "Connection error, only partial profile completed".intern());
    public static final TMXStatusCode TMX_Blocked = new TMXStatusCode("TMX_Blocked".intern(), ((AptETI.WATvjz.RWcfbn >>> 16) & 255) ^ 245, "Profiling is blocked".intern(), "Profiling is blocked.(Screen is off)".intern());
    public static final TMXStatusCode TMX_EndNotifier_NotFound = new TMXStatusCode("TMX_EndNotifier_NotFound".intern(), ((AptETI.WATvjz.qwxOfV >>> 16) & 255) ^ 198, "TMXEndNotifier not found".intern(), "TMXEndNotifier is mandatory in profile request".intern());
    public static final TMXStatusCode TMX_In_Quiet_Period = new TMXStatusCode("TMX_In_Quiet_Period".intern(), 12, "In Quiet Period".intern(), "Profiling is blocked (In Quiet Period)".intern());
    public static final TMXStatusCode TMX_Certificate_Mismatch = new TMXStatusCode("TMX_Certificate_Mismatch".intern(), (AptETI.WATvjz.rLXPVY & 255) ^ 49, "Certificate Mismatch".intern(), "The pinned certificate does not match the server's certificate".intern());
    public static final TMXStatusCode TMX_StrongAuth_Failed = new TMXStatusCode("TMX_StrongAuth_Failed".intern(), ((AptETI.WATvjz.qIJEMI >>> 8) & 255) ^ 23, "Registration / Stepup failed".intern(), "System has rejected Registration / Stepup attempt".intern());
    public static final TMXStatusCode TMX_StrongAuth_Cancelled = new TMXStatusCode("TMX_StrongAuth_Cancelled".intern(), 15, "Registration / Stepup was cancelled".intern(), "User has chosen not to proceed with Registration / Stepup".intern());
    public static final TMXStatusCode TMX_StrongAuth_Unsupported = new TMXStatusCode("TMX_StrongAuth_Unsupported".intern(), 16, "Strong Auth Method Unsupported".intern(), "Hardware/OS does not support this functionality.".intern());
    public static final TMXStatusCode TMX_StrongAuth_UserNotFound = new TMXStatusCode("TMX_StrongAuth_UserNotFound".intern(), ((AptETI.WATvjz.RMHjHv >>> 16) & 255) ^ 48, "User context not found".intern(), "User context is not registered on the device, Stepup failed".intern());
    public static final TMXStatusCode TMX_StrongAuth_AlreadyRegistered = new TMXStatusCode("TMX_StrongAuth_AlreadyRegistered".intern(), (AptETI.WATvjz.NTbXde & 255) ^ 96, "User context already registered ".intern(), "User context is already registered on the device, Registration failed".intern());
    public static final TMXStatusCode TMX_CertificateError = new TMXStatusCode("TMX_CertificateError".intern(), ((AptETI.WATvjz.vuYcpU >>> 8) & 255) ^ 242, "Certificate Error".intern(), "This exception indicates one of a variety of certificate problems".intern());
    public static final TMXStatusCode TMX_CertificateEncodingError = new TMXStatusCode("TMX_CertificateEncodingError".intern(), ((AptETI.WATvjz.kKnEPr >>> 24) & 255) ^ 119, "Certificate Encoding Error".intern(), "Certificate Encoding Exception".intern());
    public static final TMXStatusCode TMX_CertificateExpired = new TMXStatusCode("TMX_CertificateExpired".intern(), ((AptETI.WATvjz.qwxOfV >>> 8) & 255) ^ 15, "Certificate Expired".intern(), "Certificate Expired Exception".intern());
    public static final TMXStatusCode TMX_CertificateNotYetValid = new TMXStatusCode("TMX_CertificateNotYetValid".intern(), ((AptETI.WATvjz.NZNWkR >>> 16) & 255) ^ 35, "Certificate is not yet valid".intern(), "Certificate is not yet valid exception".intern());
    public static final TMXStatusCode TMX_CertificateParsingError = new TMXStatusCode("TMX_CertificateParsingError".intern(), ((AptETI.WATvjz.qQHKYR >>> 24) & 255) ^ 65, "Certificate Parsing Error".intern(), "Certificate Parsing Exception".intern());
    public static final TMXStatusCode TMX_CertPathBuilderError = new TMXStatusCode("TMX_CertPathBuilderError".intern(), 24, "Certificate Path Build Error".intern(), "An exception indicating one of a variety of problems encountered when building a certification path with a CertPathBuilder".intern());
    public static final TMXStatusCode TMX_CertPathValidatorError = new TMXStatusCode("TMX_CertPathValidatorError".intern(), ((AptETI.WATvjz.WEOXeR >>> 8) & 255) ^ 46, "Certificate Path Validator Error".intern(), "An exception indicating one of a variety of problems encountered when validating a certification path".intern());
    public static final TMXStatusCode TMX_CertStoreError = new TMXStatusCode("TMX_CertStoreError".intern(), ((AptETI.WATvjz.NZNWkR >>> 8) & 255) ^ 97, "Certificate Store Error".intern(), "An exception indicating one of a variety of problems retrieving certificates and CRLs from a CertStore".intern());
    public static final TMXStatusCode TMX_CRLError = new TMXStatusCode("TMX_CRLError".intern(), ((AptETI.WATvjz.NZNWkR >>> 24) & 255) ^ 218, "CRL Error", "Certificate Revocation List Exception");
    public static final TMXStatusCode TMX_ProfileTimeout_Error = new TMXStatusCode("TMX_ProfileTimeout_Error", ((AptETI.WATvjz.pshZuY >>> 24) & 255) ^ 192, "TMXProfile Timeout", "Profiling timed out");
    private static final /* synthetic */ TMXStatusCode[] cpzmwN = bfUPOK();

    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private TMXStatusCode(java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5) {
        /*
            r1 = this;
            r1.<init>(r2, r3)
            int r2 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            r2 = r2 ^ 4553(0x11c9, float:6.38E-42)
            if (r2 == 0) goto L3c
        L9:
            int r2 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            int r3 = r2 + 13
            r0 = 15
            if (r3 == r0) goto L2c
            r0 = 47
            if (r3 == r0) goto L1e
            r0 = 110(0x6e, float:1.54E-43)
            if (r3 == r0) goto L24
            r2 = 136(0x88, float:1.9E-43)
            if (r3 == r2) goto L33
            goto L9
        L1e:
            int r3 = r2 >> 23
            int r3 = r3 >> 25
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ = r3
        L24:
            int r3 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            r3 = r3 ^ 3178(0xc6a, float:4.453E-42)
            int r3 = r3 + r2
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ = r3
            goto L3c
        L2c:
            int r3 = r2 * 98
            r3 = r3 ^ 5201(0x1451, float:7.288E-42)
            int r3 = r3 + r2
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ = r3
        L33:
            int r2 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            int r2 = r2 * 117
            r2 = r2 ^ 1596(0x63c, float:2.236E-42)
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ = r2
            goto L9
        L3c:
            int r2 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.XZB
            r2 = r2 ^ 1809(0x711, float:2.535E-42)
            if (r2 == 0) goto La4
        L42:
            int r1 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.XZB
            int r2 = r1 + 13
            r3 = 80
            if (r2 == r3) goto L5c
            r3 = 253(0xfd, float:3.55E-43)
            if (r2 == r3) goto L4f
            goto L42
        L4f:
            int r1 = r1 % 59
            int r1 = r1 % 60
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.XZB = r1
            int r1 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            r1 = r1 ^ 4553(0x11c9, float:6.38E-42)
            if (r1 == 0) goto L42
            goto L67
        L5c:
            int r2 = r1 + r1
            int r2 = r2 + r1
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.XZB = r2
            int r1 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            r1 = r1 ^ 4553(0x11c9, float:6.38E-42)
            if (r1 == 0) goto L42
        L67:
            int r1 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            int r2 = r1 + 26
            r3 = 14
            if (r2 == r3) goto L9d
            r3 = 111(0x6f, float:1.56E-43)
            if (r2 == r3) goto L8e
            r3 = 143(0x8f, float:2.0E-43)
            if (r2 == r3) goto L83
            r3 = 246(0xf6, float:3.45E-43)
            if (r2 == r3) goto L7c
            goto L67
        L7c:
            r1 = r1 ^ 1963(0x7ab, float:2.751E-42)
            int r1 = r1 % 21
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ = r1
            goto L67
        L83:
            int r1 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            int r1 = r1 * 52
            r1 = r1 ^ 1660(0x67c, float:2.326E-42)
            int r1 = r1 * 114
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ = r1
            goto L83
        L8e:
            int r1 = com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ
            r2 = 91
            r3 = 116(0x74, float:1.63E-43)
            r4 = 101(0x65, float:1.42E-43)
            int r1 = androidx.camera.camera2.adapter.b0.C(r1, r4, r2, r3)
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ = r1
            goto L8e
        L9d:
            int r1 = r1 * 3
            int r1 = r1 % 123
            com.lexisnexisrisk.threatmetrix.TMXStatusCode.hkQ = r1
            goto L42
        La4:
            r1.ViWPj = r4
            r1.vUSYm = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lexisnexisrisk.threatmetrix.TMXStatusCode.<init>(java.lang.String, int, java.lang.String, java.lang.String):void");
    }

    private static /* synthetic */ TMXStatusCode[] bfUPOK() {
        TMXStatusCode[] tMXStatusCodeArr = new TMXStatusCode[((AptETI.WATvjz.hEfLfk >>> 8) & 255) ^ 225];
        tMXStatusCodeArr[0] = TMX_NotYet;
        tMXStatusCodeArr[1] = TMX_OK;
        tMXStatusCodeArr[2] = TMX_Connection_Error;
        tMXStatusCodeArr[3] = TMX_HostNotFound_Error;
        tMXStatusCodeArr[4] = TMX_NetworkTimeout_Error;
        tMXStatusCodeArr[5] = TMX_Internal_Error;
        tMXStatusCodeArr[6] = TMX_HostVerification_Error;
        tMXStatusCodeArr[7] = TMX_Interrupted_Error;
        tMXStatusCodeArr[8] = TMX_ConfigurationError;
        tMXStatusCodeArr[((AptETI.WATvjz.pbcqWv >>> 8) & 255) ^ TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK] = TMX_PartialProfile;
        tMXStatusCodeArr[((AptETI.WATvjz.pVaSYV >>> 8) & 255) ^ 42] = TMX_Blocked;
        tMXStatusCodeArr[(AptETI.WATvjz.NTbXde & 255) ^ 121] = TMX_EndNotifier_NotFound;
        tMXStatusCodeArr[12] = TMX_In_Quiet_Period;
        tMXStatusCodeArr[((AptETI.WATvjz.qQHKYR >>> 16) & 255) ^ 24] = TMX_Certificate_Mismatch;
        tMXStatusCodeArr[((AptETI.WATvjz.VhvPhR >>> 16) & 255) ^ 238] = TMX_StrongAuth_Failed;
        tMXStatusCodeArr[15] = TMX_StrongAuth_Cancelled;
        tMXStatusCodeArr[16] = TMX_StrongAuth_Unsupported;
        tMXStatusCodeArr[((AptETI.WATvjz.NEqOWq >>> 8) & 255) ^ 167] = TMX_StrongAuth_UserNotFound;
        tMXStatusCodeArr[(AptETI.WATvjz.viPzNA & 255) ^ 171] = TMX_StrongAuth_AlreadyRegistered;
        tMXStatusCodeArr[((AptETI.WATvjz.hZBQFP >>> 8) & 255) ^ 212] = TMX_CertificateError;
        tMXStatusCodeArr[((AptETI.WATvjz.NZNWkR >>> 24) & 255) ^ 213] = TMX_CertificateEncodingError;
        tMXStatusCodeArr[((AptETI.WATvjz.WEOXeR >>> 24) & 255) ^ 84] = TMX_CertificateExpired;
        tMXStatusCodeArr[((AptETI.WATvjz.qIJEMI >>> 16) & 255) ^ 174] = TMX_CertificateNotYetValid;
        tMXStatusCodeArr[((AptETI.WATvjz.NZNWkR >>> 24) & 255) ^ 214] = TMX_CertificateParsingError;
        tMXStatusCodeArr[24] = TMX_CertPathBuilderError;
        tMXStatusCodeArr[(AptETI.WATvjz.zBBcD & 255) ^ 251] = TMX_CertPathValidatorError;
        tMXStatusCodeArr[(AptETI.WATvjz.VhvPhR & 255) ^ 60] = TMX_CertStoreError;
        tMXStatusCodeArr[((AptETI.WATvjz.RMHjHv >>> 16) & 255) ^ 58] = TMX_CRLError;
        tMXStatusCodeArr[((AptETI.WATvjz.qwxOfV >>> 16) & 255) ^ 209] = TMX_ProfileTimeout_Error;
        return tMXStatusCodeArr;
    }

    public static TMXStatusCode valueOf(String str) {
        return (TMXStatusCode) Enum.valueOf(TMXStatusCode.class, str);
    }

    public static TMXStatusCode[] values() {
        return (TMXStatusCode[]) cpzmwN.clone();
    }

    public String getDesc() {
        return this.vUSYm;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.ViWPj;
    }
}
