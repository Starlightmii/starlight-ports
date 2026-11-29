package com.oplus.systemui.plugins.r8;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Ca extends AbstractC0732za {
    public boolean b;
    public File[] c;
    public int d;
    public final /* synthetic */ Da e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ca(Da da, File rootDir) {
        super(rootDir);
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        this.e = da;
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r0.length == 0) goto L22;
     */
    @Override // com.oplus.systemui.plugins.r8.Ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File a() {
        /*
            r5 = this;
            boolean r0 = r5.b
            java.io.File r1 = r5.a
            com.oplus.systemui.plugins.r8.Da r2 = r5.e
            if (r0 != 0) goto L13
            com.oplus.systemui.plugins.r8.pl r0 = r2.f
            com.oplus.systemui.plugins.r8.Fa r0 = (com.oplus.systemui.plugins.r8.Fa) r0
            r0.getClass()
            r0 = 1
            r5.b = r0
            return r1
        L13:
            java.io.File[] r0 = r5.c
            r3 = 0
            if (r0 == 0) goto L29
            int r4 = r5.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.length
            if (r4 >= r0) goto L21
            goto L29
        L21:
            com.oplus.systemui.plugins.r8.pl r5 = r2.f
            com.oplus.systemui.plugins.r8.Fa r5 = (com.oplus.systemui.plugins.r8.Fa) r5
            r5.getClass()
            return r3
        L29:
            java.io.File[] r0 = r5.c
            if (r0 != 0) goto L4e
            java.io.File[] r0 = r1.listFiles()
            r5.c = r0
            if (r0 != 0) goto L3c
            com.oplus.systemui.plugins.r8.pl r0 = r2.f
            com.oplus.systemui.plugins.r8.Fa r0 = (com.oplus.systemui.plugins.r8.Fa) r0
            r0.getClass()
        L3c:
            java.io.File[] r0 = r5.c
            if (r0 == 0) goto L46
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.length
            if (r0 != 0) goto L4e
        L46:
            com.oplus.systemui.plugins.r8.pl r5 = r2.f
            com.oplus.systemui.plugins.r8.Fa r5 = (com.oplus.systemui.plugins.r8.Fa) r5
            r5.getClass()
            return r3
        L4e:
            java.io.File[] r0 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r5.d
            int r2 = r1 + 1
            r5.d = r2
            r5 = r0[r1]
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.r8.Ca.a():java.io.File");
    }
}
