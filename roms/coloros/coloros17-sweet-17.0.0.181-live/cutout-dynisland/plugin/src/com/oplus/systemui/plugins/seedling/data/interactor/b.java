package com.oplus.systemui.plugins.seedling.data.interactor;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.oplus.systemui.plugins.seedling.state.d {
    public final /* synthetic */ int a;
    public final /* synthetic */ m b;

    public /* synthetic */ b(m mVar, int i) {
        this.a = i;
        this.b = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0016 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v4 java.lang.Object, still in use, count: 2, list:
          (r4v4 java.lang.Object) from 0x0053: PHI (r4 I:??) = (r4v1 java.lang.Object), (r4v4 java.lang.Object) binds: [B:15:0x0052, B:34:0x0053] A[DONT_GENERATE, DONT_INLINE]
          (r4v4 java.lang.Object) from 0x004a: CHECK_CAST (com.oplus.systemui.plugins.seedling.data.interactor.n) (r4v4 java.lang.Object)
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
    @Override // com.oplus.systemui.plugins.seedling.state.d
    public final void a(android.os.Bundle r8) {
        /*
            r7 = this;
            int r0 = r7.a
            switch(r0) {
                case 0: goto L9a;
                case 1: goto L6c;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.systemui.plugins.seedling.data.interactor.m r7 = r7.b
            java.util.LinkedHashMap r0 = r7.d
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L6b
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.String r2 = "SCENE"
            java.lang.String r2 = r8.getString(r2)
            java.lang.String r3 = "FRONT_TASK"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            r3 = 0
            if (r2 == 0) goto L61
            java.lang.Object r2 = r1.getKey()
            com.oplus.systemui.plugins.livealert.lib.EntryType r2 = (com.oplus.systemui.plugins.livealert.lib.EntryType) r2
            java.util.List r2 = r7.a(r2)
            java.util.Iterator r2 = r2.iterator()
        L3f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L52
            java.lang.Object r4 = r2.next()
            r5 = r4
            com.oplus.systemui.plugins.seedling.data.interactor.n r5 = (com.oplus.systemui.plugins.seedling.data.interactor.n) r5
            int r5 = r5.i
            r6 = 3
            if (r5 != r6) goto L3f
            goto L53
        L52:
            r4 = 0
        L53:
            com.oplus.systemui.plugins.seedling.data.interactor.n r4 = (com.oplus.systemui.plugins.seedling.data.interactor.n) r4
            if (r4 == 0) goto L16
            java.lang.Object r1 = r1.getKey()
            com.oplus.systemui.plugins.livealert.lib.EntryType r1 = (com.oplus.systemui.plugins.livealert.lib.EntryType) r1
            r7.c(r1, r3)
            goto L16
        L61:
            java.lang.Object r1 = r1.getKey()
            com.oplus.systemui.plugins.livealert.lib.EntryType r1 = (com.oplus.systemui.plugins.livealert.lib.EntryType) r1
            r7.c(r1, r3)
            goto L16
        L6b:
            return
        L6c:
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e r8 = com.oplus.systemui.plugins.seedling.state.g.f
            com.oplus.systemui.plugins.seedling.state.g r8 = r8.A()
            int r8 = r8.c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "lightEffectObserver "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Origin"
            java.lang.String r2 = "LiveAlertInteractorImpl"
            com.oplus.systemui.plugins.common.util.o.t(r1, r2, r0)
            com.oplus.systemui.plugins.seedling.data.interactor.f r0 = new com.oplus.systemui.plugins.seedling.data.interactor.f
            com.oplus.systemui.plugins.seedling.data.interactor.m r7 = r7.b
            r1 = 0
            r0.<init>(r7, r8, r1)
            com.oplus.systemui.plugins.common.util.n.a(r0)
            return
        L9a:
            java.lang.String r0 = "res"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.systemui.plugins.seedling.data.interactor.m r7 = r7.b
            com.oplus.systemui.plugins.seedling.data.interactor.b r7 = r7.j
            r7.a(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.seedling.data.interactor.b.a(android.os.Bundle):void");
    }
}
