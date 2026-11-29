package com.oplus.systemui.livealert.classic.source;

import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.android.systemui.plugins.template.TemplateProxy;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ StatusBarNotification c;

    public /* synthetic */ a(StatusBarNotification statusBarNotification, int i) {
        this.b = i;
        this.c = statusBarNotification;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[LOOP:1: B:35:0x0084->B:57:?, LOOP_END, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v12 java.lang.Object, still in use, count: 2, list:
          (r1v12 java.lang.Object) from 0x0067: PHI (r1 I:??) = (r1v5 java.lang.Object), (r1v12 java.lang.Object) binds: [B:29:0x0066, B:53:0x0067] A[DONT_GENERATE, DONT_INLINE]
          (r1v12 java.lang.Object) from 0x0053: CHECK_CAST (com.oplus.systemui.livealert.template.origin.b) (r1v12 java.lang.Object)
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
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.livealert.classic.source.a.run():void");
    }

    public /* synthetic */ a(StatusBarNotification statusBarNotification, Bundle bundle, TemplateProxy.Listener listener) {
        this.b = 2;
        this.c = statusBarNotification;
    }
}
