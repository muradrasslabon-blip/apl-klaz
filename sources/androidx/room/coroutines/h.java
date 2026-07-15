package androidx.room.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends androidx.collection.w {
    public final /* synthetic */ i a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(25);
        this.a = iVar;
    }

    @Override // androidx.collection.w
    public final Object create(Object obj) {
        String str = (String) obj;
        str.getClass();
        return this.a.a.S0(str);
    }

    @Override // androidx.collection.w
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) throws Exception {
        Object obj4 = (String) obj;
        androidx.sqlite.c cVar = (androidx.sqlite.c) obj2;
        obj4.getClass();
        cVar.getClass();
        cVar.close();
        super.entryRemoved(z, obj4, cVar, (androidx.sqlite.c) obj3);
    }
}
