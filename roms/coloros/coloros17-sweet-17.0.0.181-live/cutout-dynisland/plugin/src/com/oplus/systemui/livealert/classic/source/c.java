package com.oplus.systemui.livealert.classic.source;

import android.service.notification.StatusBarNotification;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ StatusBarNotification c;
    public final /* synthetic */ f d;

    public /* synthetic */ c(StatusBarNotification statusBarNotification, f fVar) {
        this.b = 1;
        this.c = statusBarNotification;
        this.d = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070 A[LOOP:1: B:22:0x006a->B:24:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00be A[LOOP:3: B:36:0x00b8->B:38:0x00be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[LOOP:2: B:26:0x0082->B:57:?, LOOP_END, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v17 java.lang.Object, still in use, count: 2, list:
          (r2v17 java.lang.Object) from 0x0050: PHI (r2 I:??) = (r2v12 java.lang.Object), (r2v17 java.lang.Object) binds: [B:16:0x004f, B:52:0x0050] A[DONT_GENERATE, DONT_INLINE]
          (r2v17 java.lang.Object) from 0x003c: CHECK_CAST (com.oplus.systemui.livealert.classic.origin.e) (r2v17 java.lang.Object)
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
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.livealert.classic.source.c.run():void");
    }

    public /* synthetic */ c(f fVar, StatusBarNotification statusBarNotification, int i) {
        this.b = i;
        this.d = fVar;
        this.c = statusBarNotification;
    }
}
