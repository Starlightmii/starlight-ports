package com.oplus.systemui.plugins.r8;

import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.yg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0710yg implements P7 {
    public final MergePaths$MergePathsMode a;
    public final boolean b;

    public C0710yg(String str, MergePaths$MergePathsMode mergePaths$MergePathsMode, boolean z) {
        this.a = mergePaths$MergePathsMode;
        this.b = z;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        if (bVar.n) {
            return new C0738zg(this);
        }
        AbstractC0068bf.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.a + '}';
    }
}
