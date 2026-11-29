package h8;

import com.oplus.anim.model.content.MergePaths$MergePathsMode;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MergePaths$MergePathsMode f9532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9533b;

    public g(String str, MergePaths$MergePathsMode mergePaths$MergePathsMode, boolean z10) {
        this.f9532a = mergePaths$MergePathsMode;
        this.f9533b = z10;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        if (iVar.f7275s) {
            return new c8.m(this);
        }
        l8.c.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f9532a + '}';
    }
}
