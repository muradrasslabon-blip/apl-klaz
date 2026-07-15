package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y7 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r1.equals("NEGOTIABLE") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.equals("FIXED") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r1.equals("FREE") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (r1.equals("VB") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        return ebk.data.entities.models.ad.a8.VB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        if (r1.equals("GIVE_AWAY") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        return ebk.data.entities.models.ad.a8.FREE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        if (r1.equals("SPECIFIED_AMOUNT") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0051, code lost:
    
        return ebk.data.entities.models.ad.a8.FIXED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals("PLEASE_CONTACT") == false) goto L33;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static ebk.data.entities.models.ad.a8 a(java.lang.String r1) {
        /*
            if (r1 == 0) goto L52
            int r0 = r1.hashCode()
            switch(r0) {
                case -1206939161: goto L46;
                case -23039140: goto L3a;
                case 2732: goto L2e;
                case 2166380: goto L25;
                case 66907988: goto L1c;
                case 449606382: goto L13;
                case 1601950891: goto La;
                default: goto L9;
            }
        L9:
            goto L52
        La:
            java.lang.String r0 = "PLEASE_CONTACT"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L37
            goto L52
        L13:
            java.lang.String r0 = "NEGOTIABLE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L37
            goto L52
        L1c:
            java.lang.String r0 = "FIXED"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4f
            goto L52
        L25:
            java.lang.String r0 = "FREE"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L43
            goto L52
        L2e:
            java.lang.String r0 = "VB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L37
            goto L52
        L37:
            ebk.data.entities.models.ad.a8 r1 = ebk.data.entities.models.ad.a8.VB
            return r1
        L3a:
            java.lang.String r0 = "GIVE_AWAY"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L43
            goto L52
        L43:
            ebk.data.entities.models.ad.a8 r1 = ebk.data.entities.models.ad.a8.FREE
            return r1
        L46:
            java.lang.String r0 = "SPECIFIED_AMOUNT"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4f
            goto L52
        L4f:
            ebk.data.entities.models.ad.a8 r1 = ebk.data.entities.models.ad.a8.FIXED
            return r1
        L52:
            ebk.data.entities.models.ad.a8 r1 = ebk.data.entities.models.ad.a8.UNDEFINED
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.ad.y7.a(java.lang.String):ebk.data.entities.models.ad.a8");
    }

    public final kotlinx.serialization.b serializer() {
        return ebk.data.entities.serializers.a.a;
    }
}
