package ebk.ui.msgbox.messages.vm;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements kotlinx.coroutines.flow.i {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlinx.coroutines.flow.i b;
    public final /* synthetic */ f0 c;

    public /* synthetic */ v(kotlinx.coroutines.flow.i iVar, f0 f0Var, int i) {
        this.a = i;
        this.b = iVar;
        this.c = f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // kotlinx.coroutines.flow.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            int r0 = r10.a
            kotlin.c0 r1 = kotlin.c0.a
            ebk.ui.msgbox.messages.vm.f0 r2 = r10.c
            kotlinx.coroutines.flow.i r3 = r10.b
            r4 = 0
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = 1
            switch(r0) {
                case 0: goto L51;
                default: goto L11;
            }
        L11:
            boolean r0 = r12 instanceof ebk.ui.msgbox.messages.vm.e0
            if (r0 == 0) goto L22
            r0 = r12
            ebk.ui.msgbox.messages.vm.e0 r0 = (ebk.ui.msgbox.messages.vm.e0) r0
            int r8 = r0.k
            r9 = r8 & r6
            if (r9 == 0) goto L22
            int r8 = r8 - r6
            r0.k = r8
            goto L27
        L22:
            ebk.ui.msgbox.messages.vm.e0 r0 = new ebk.ui.msgbox.messages.vm.e0
            r0.<init>(r10, r12)
        L27:
            java.lang.Object r10 = r0.j
            kotlin.coroutines.intrinsics.a r12 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r6 = r0.k
            if (r6 == 0) goto L3a
            if (r6 != r7) goto L35
            kotlin.p.n(r10)
            goto L50
        L35:
            com.braze.l1.a(r5)
            r1 = r4
            goto L50
        L3a:
            kotlin.p.n(r10)
            ebk.ui.msgbox.messages.state.b r11 = (ebk.ui.msgbox.messages.state.b) r11
            com.kameleoon.network.j r10 = r2.b
            ebk.ui.msgbox.messages.vm.f0 r2 = r2.C
            ebk.ui.msgbox.messages.state.c r10 = r10.v(r11, r2)
            r0.k = r7
            java.lang.Object r10 = r3.emit(r10, r0)
            if (r10 != r12) goto L50
            r1 = r12
        L50:
            return r1
        L51:
            boolean r0 = r12 instanceof ebk.ui.msgbox.messages.vm.u
            if (r0 == 0) goto L62
            r0 = r12
            ebk.ui.msgbox.messages.vm.u r0 = (ebk.ui.msgbox.messages.vm.u) r0
            int r8 = r0.k
            r9 = r8 & r6
            if (r9 == 0) goto L62
            int r8 = r8 - r6
            r0.k = r8
            goto L67
        L62:
            ebk.ui.msgbox.messages.vm.u r0 = new ebk.ui.msgbox.messages.vm.u
            r0.<init>(r10, r12)
        L67:
            java.lang.Object r10 = r0.j
            kotlin.coroutines.intrinsics.a r12 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r6 = r0.k
            if (r6 == 0) goto L7a
            if (r6 != r7) goto L75
            kotlin.p.n(r10)
            goto L8e
        L75:
            com.braze.l1.a(r5)
            r1 = r4
            goto L8e
        L7a:
            kotlin.p.n(r10)
            ebk.data.entities.models.messagebox.m0 r11 = (ebk.data.entities.models.messagebox.m0) r11
            java.util.List r10 = r11.c
            java.lang.String r10 = ebk.ui.msgbox.messages.vm.f0.h6(r2, r10)
            r0.k = r7
            java.lang.Object r10 = r3.emit(r10, r0)
            if (r10 != r12) goto L8e
            r1 = r12
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.ui.msgbox.messages.vm.v.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
