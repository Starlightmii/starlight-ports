package com.google.common.cache;

import java.util.AbstractQueue;

/* JADX INFO: loaded from: classes.dex */
public final class q extends com.google.common.collect.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6113b;
    public final /* synthetic */ AbstractQueue c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(AbstractQueue abstractQueue, r0 r0Var, int i9) {
        super(r0Var);
        this.f6113b = i9;
        this.c = abstractQueue;
    }

    @Override // com.google.common.collect.i0
    public final Object a(Object obj) {
        switch (this.f6113b) {
            case 0:
                r0 nextInAccessQueue = ((r0) obj).getNextInAccessQueue();
                if (nextInAccessQueue == ((p) ((r) this.c).f6116b)) {
                    return null;
                }
                return nextInAccessQueue;
            default:
                r0 nextInWriteQueue = ((r0) obj).getNextInWriteQueue();
                if (nextInWriteQueue == ((p) ((r) this.c).f6116b)) {
                    return null;
                }
                return nextInWriteQueue;
        }
    }
}
