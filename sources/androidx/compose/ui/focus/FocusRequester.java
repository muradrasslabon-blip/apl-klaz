package androidx.compose.ui.focus;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class FocusRequester {
    public static final FocusRequester b = new FocusRequester();
    public static final FocusRequester c = new FocusRequester();
    public static final FocusRequester d = new FocusRequester();
    public final androidx.compose.runtime.collection.b a = new androidx.compose.runtime.collection.b(new a0[16], 0);

    /* JADX WARN: Code restructure failed: missing block: B:69:0x004b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(androidx.compose.ui.focus.FocusRequester r12) {
        /*
            r12.getClass()
            androidx.compose.ui.focus.FocusRequester r0 = androidx.compose.ui.focus.FocusRequester.b
            java.lang.String r1 = "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"
            if (r12 == r0) goto Lc3
            androidx.compose.ui.focus.FocusRequester r0 = androidx.compose.ui.focus.FocusRequester.c
            if (r12 == r0) goto Lbf
            androidx.compose.runtime.collection.b r12 = r12.a
            int r0 = r12.c
            if (r0 != 0) goto L1b
            java.lang.String r12 = "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r12)
            return
        L1b:
            java.lang.Object[] r12 = r12.a
            r1 = 0
            r2 = r1
        L1f:
            if (r2 >= r0) goto Lbe
            r3 = r12[r2]
            androidx.compose.ui.focus.a0 r3 = (androidx.compose.ui.focus.a0) r3
            r4 = r3
            androidx.compose.ui.q r4 = (androidx.compose.ui.q) r4
            androidx.compose.ui.q r4 = r4.a
            boolean r4 = r4.n
            if (r4 != 0) goto L33
            java.lang.String r4 = "visitChildren called on an unattached node"
            androidx.compose.ui.internal.a.b(r4)
        L33:
            androidx.compose.runtime.collection.b r4 = new androidx.compose.runtime.collection.b
            r5 = 16
            androidx.compose.ui.q[] r6 = new androidx.compose.ui.q[r5]
            r4.<init>(r6, r1)
            androidx.compose.ui.q r3 = (androidx.compose.ui.q) r3
            androidx.compose.ui.q r3 = r3.a
            androidx.compose.ui.q r6 = r3.f
            if (r6 != 0) goto L48
            androidx.compose.ui.node.l.b(r4, r3)
            goto L4b
        L48:
            r4.b(r6)
        L4b:
            int r3 = r4.c
            if (r3 == 0) goto Lba
            int r3 = r3 + (-1)
            java.lang.Object r3 = r4.k(r3)
            androidx.compose.ui.q r3 = (androidx.compose.ui.q) r3
            int r6 = r3.d
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 != 0) goto L61
            androidx.compose.ui.node.l.b(r4, r3)
            goto L4b
        L61:
            if (r3 == 0) goto L4b
            int r6 = r3.c
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto Lb7
            r6 = 0
            r7 = r6
        L6b:
            if (r3 == 0) goto L4b
            boolean r8 = r3 instanceof androidx.compose.ui.focus.g0
            if (r8 == 0) goto L7b
            androidx.compose.ui.focus.g0 r3 = (androidx.compose.ui.focus.g0) r3
            r8 = 7
            boolean r3 = r3.l1(r8)
            if (r3 == 0) goto Lb2
            goto Lba
        L7b:
            int r8 = r3.c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto Lb2
            boolean r8 = r3 instanceof androidx.compose.ui.node.k
            if (r8 == 0) goto Lb2
            r8 = r3
            androidx.compose.ui.node.k r8 = (androidx.compose.ui.node.k) r8
            androidx.compose.ui.q r8 = r8.p
            r9 = r1
        L8b:
            r10 = 1
            if (r8 == 0) goto Laf
            int r11 = r8.c
            r11 = r11 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto Lac
            int r9 = r9 + 1
            if (r9 != r10) goto L9a
            r3 = r8
            goto Lac
        L9a:
            if (r7 != 0) goto La3
            androidx.compose.runtime.collection.b r7 = new androidx.compose.runtime.collection.b
            androidx.compose.ui.q[] r10 = new androidx.compose.ui.q[r5]
            r7.<init>(r10, r1)
        La3:
            if (r3 == 0) goto La9
            r7.b(r3)
            r3 = r6
        La9:
            r7.b(r8)
        Lac:
            androidx.compose.ui.q r8 = r8.f
            goto L8b
        Laf:
            if (r9 != r10) goto Lb2
            goto L6b
        Lb2:
            androidx.compose.ui.q r3 = androidx.compose.ui.node.l.e(r7)
            goto L6b
        Lb7:
            androidx.compose.ui.q r3 = r3.f
            goto L61
        Lba:
            int r2 = r2 + 1
            goto L1f
        Lbe:
            return
        Lbf:
            com.braze.l1.a(r1)
            return
        Lc3:
            com.braze.l1.a(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusRequester.b(androidx.compose.ui.focus.FocusRequester):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x008e, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00fa, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusRequester.a():void");
    }
}
