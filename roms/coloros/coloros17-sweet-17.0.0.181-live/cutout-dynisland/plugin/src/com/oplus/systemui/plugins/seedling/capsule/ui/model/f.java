package com.oplus.systemui.plugins.seedling.capsule.ui.model;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final Object a;
    public final String b;
    public final ContentState c;

    public f(List viewList, String currentKey, ContentState contentState) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        this.a = viewList;
        this.b = currentKey;
        this.c = contentState;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public static f a(f fVar, String currentKey, ContentState contentState, int i) {
        ?? viewList = fVar.a;
        if ((i & 4) != 0) {
            contentState = fVar.c;
        }
        fVar.getClass();
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        return new f(viewList, currentKey, contentState);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final boolean b() {
        ContentState contentState = ContentState.b;
        ?? r1 = this.a;
        ContentState contentState2 = this.c;
        return (contentState2 == contentState && r1.size() > 1) || (contentState2 == ContentState.c && !r1.isEmpty());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.a, fVar.a) && Intrinsics.areEqual(this.b, fVar.b) && this.c == fVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0517rj.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "CapsuleContainerUiState(viewList=" + this.a + ", currentKey=" + this.b + ", contentState=" + this.c + ")";
    }
}
