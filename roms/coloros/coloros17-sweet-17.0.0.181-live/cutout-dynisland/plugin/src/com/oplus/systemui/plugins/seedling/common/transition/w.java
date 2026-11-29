package com.oplus.systemui.plugins.seedling.common.transition;

import com.oplus.wrapper.view.RemoteAnimationTarget;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class w {
    public final e a;
    public final RemoteAnimationTarget b;
    public final RemoteAnimationTarget c;
    public final ArrayList d;
    public final Pair e;
    public final Integer f;
    public final c g;

    public w(e controller, RemoteAnimationTarget windowTarget, RemoteAnimationTarget remoteAnimationTarget, ArrayList behindApps, Pair startPair, Integer num, c cVar) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(windowTarget, "windowTarget");
        Intrinsics.checkNotNullParameter(behindApps, "behindApps");
        Intrinsics.checkNotNullParameter(startPair, "startPair");
        this.a = controller;
        this.b = windowTarget;
        this.c = remoteAnimationTarget;
        this.d = behindApps;
        this.e = startPair;
        this.f = num;
        this.g = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.areEqual(this.a, wVar.a) && Intrinsics.areEqual(this.b, wVar.b) && Intrinsics.areEqual(this.c, wVar.c) && Intrinsics.areEqual(this.d, wVar.d) && Intrinsics.areEqual(this.e, wVar.e) && Intrinsics.areEqual(this.f, wVar.f) && Intrinsics.areEqual(this.g, wVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        RemoteAnimationTarget remoteAnimationTarget = this.c;
        int iHashCode2 = (this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (remoteAnimationTarget == null ? 0 : remoteAnimationTarget.hashCode())) * 31)) * 31)) * 31;
        Integer num = this.f;
        return this.g.hashCode() + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "WindowData(controller=" + this.a + ", windowTarget=" + this.b + ", navBarTarget=" + this.c + ", behindApps=" + this.d + ", startPair=" + this.e + ", windowBackgroundColor=" + this.f + ", listener=" + this.g + ")";
    }
}
