package com.oplus.systemui.livealert.notification.source;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ f c;
    public final /* synthetic */ List d;

    public /* synthetic */ b(f fVar, List list) {
        this.b = 1;
        this.c = fVar;
        this.d = list;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[LOOP:5: B:55:0x0121->B:113:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0127  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v11 java.lang.Object, still in use, count: 2, list:
          (r9v11 java.lang.Object) from 0x00e0: PHI (r9 I:??) = (r9v1 java.lang.Object), (r9v11 java.lang.Object) binds: [B:40:0x00df, B:106:0x00e0] A[DONT_GENERATE, DONT_INLINE]
          (r9v11 java.lang.Object) from 0x00cc: CHECK_CAST (com.oplus.systemui.livealert.notification.origin.d) (r9v11 java.lang.Object)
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
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.livealert.notification.source.b.run():void");
    }

    public /* synthetic */ b(List list, f fVar, int i) {
        this.b = i;
        this.d = list;
        this.c = fVar;
    }
}
