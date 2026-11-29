package com.oplus.systemui.livealert.seedling.origin;

import android.content.BroadcastReceiver;

/* JADX INFO: loaded from: classes.dex */
public final class q extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public void a(String str, boolean z) {
        com.heytap.log.strategy.f fVar = ((r) this.b).c;
        j jVar = fVar instanceof j ? (j) fVar : null;
        if (!z || (jVar != null && jVar.g.contains(str))) {
            if (jVar != null) {
                jVar.g.remove(str);
            }
        } else if (jVar != null) {
            jVar.g.add(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:115:0x03eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v27 java.lang.Object, still in use, count: 2, list:
          (r2v27 java.lang.Object) from 0x03be: PHI (r2 I:??) = (r2v24 java.lang.Object), (r2v27 java.lang.Object) binds: [B:111:0x03bd, B:288:0x03be] A[DONT_GENERATE, DONT_INLINE]
          (r2v27 java.lang.Object) from 0x03b2: CHECK_CAST (com.oplus.systemui.plugins.seedling.card.data.model.a) (r2v27 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r35, android.content.Intent r36) {
        /*
            Method dump skipped, instruction units count: 1938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.livealert.seedling.origin.q.onReceive(android.content.Context, android.content.Intent):void");
    }
}
