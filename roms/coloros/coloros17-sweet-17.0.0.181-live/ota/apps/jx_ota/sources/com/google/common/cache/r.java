package com.google.common.cache;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f6116b;

    public r(int i9) {
        this.f6115a = i9;
        switch (i9) {
            case 1:
                p pVar = new p(1);
                pVar.f6112b = pVar;
                pVar.c = pVar;
                this.f6116b = pVar;
                break;
            default:
                p pVar2 = new p(0);
                pVar2.f6112b = pVar2;
                pVar2.c = pVar2;
                this.f6116b = pVar2;
                break;
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        o oVar = this.f6116b;
        switch (this.f6115a) {
            case 0:
                p pVar = (p) oVar;
                r0 r0Var = pVar.f6112b;
                while (r0Var != pVar) {
                    r0 nextInAccessQueue = r0Var.getNextInAccessQueue();
                    Logger logger = m0.B;
                    LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
                    r0Var.setNextInAccessQueue(localCache$NullEntry);
                    r0Var.setPreviousInAccessQueue(localCache$NullEntry);
                    r0Var = nextInAccessQueue;
                }
                pVar.f6112b = pVar;
                pVar.c = pVar;
                break;
            default:
                p pVar2 = (p) oVar;
                r0 r0Var2 = pVar2.f6112b;
                while (r0Var2 != pVar2) {
                    r0 nextInWriteQueue = r0Var2.getNextInWriteQueue();
                    Logger logger2 = m0.B;
                    LocalCache$NullEntry localCache$NullEntry2 = LocalCache$NullEntry.INSTANCE;
                    r0Var2.setNextInWriteQueue(localCache$NullEntry2);
                    r0Var2.setPreviousInWriteQueue(localCache$NullEntry2);
                    r0Var2 = nextInWriteQueue;
                }
                pVar2.f6112b = pVar2;
                pVar2.c = pVar2;
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f6115a) {
            case 0:
                return ((r0) obj).getNextInAccessQueue() != LocalCache$NullEntry.INSTANCE;
            default:
                return ((r0) obj).getNextInWriteQueue() != LocalCache$NullEntry.INSTANCE;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f6115a) {
            case 0:
                p pVar = (p) this.f6116b;
                return pVar.f6112b == pVar;
            default:
                p pVar2 = (p) this.f6116b;
                return pVar2.f6112b == pVar2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6115a) {
            case 0:
                p pVar = (p) this.f6116b;
                r0 r0Var = pVar.f6112b;
                if (r0Var == pVar) {
                    r0Var = null;
                }
                return new q(this, r0Var, 0);
            default:
                p pVar2 = (p) this.f6116b;
                r0 r0Var2 = pVar2.f6112b;
                if (r0Var2 == pVar2) {
                    r0Var2 = null;
                }
                return new q(this, r0Var2, 1);
        }
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        o oVar = this.f6116b;
        switch (this.f6115a) {
            case 0:
                r0 r0Var = (r0) obj;
                r0 previousInAccessQueue = r0Var.getPreviousInAccessQueue();
                r0 nextInAccessQueue = r0Var.getNextInAccessQueue();
                Logger logger = m0.B;
                previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                p pVar = (p) oVar;
                r0 r0Var2 = pVar.c;
                r0Var2.setNextInAccessQueue(r0Var);
                r0Var.setPreviousInAccessQueue(r0Var2);
                r0Var.setNextInAccessQueue(pVar);
                pVar.c = r0Var;
                break;
            default:
                r0 r0Var3 = (r0) obj;
                r0 previousInWriteQueue = r0Var3.getPreviousInWriteQueue();
                r0 nextInWriteQueue = r0Var3.getNextInWriteQueue();
                Logger logger2 = m0.B;
                previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                p pVar2 = (p) oVar;
                r0 r0Var4 = pVar2.c;
                r0Var4.setNextInWriteQueue(r0Var3);
                r0Var3.setPreviousInWriteQueue(r0Var4);
                r0Var3.setNextInWriteQueue(pVar2);
                pVar2.c = r0Var3;
                break;
        }
        return true;
    }

    @Override // java.util.Queue
    public final Object peek() {
        switch (this.f6115a) {
            case 0:
                p pVar = (p) this.f6116b;
                r0 r0Var = pVar.f6112b;
                if (r0Var == pVar) {
                    return null;
                }
                return r0Var;
            default:
                p pVar2 = (p) this.f6116b;
                r0 r0Var2 = pVar2.f6112b;
                if (r0Var2 == pVar2) {
                    return null;
                }
                return r0Var2;
        }
    }

    @Override // java.util.Queue
    public final Object poll() {
        switch (this.f6115a) {
            case 0:
                p pVar = (p) this.f6116b;
                r0 r0Var = pVar.f6112b;
                if (r0Var == pVar) {
                    return null;
                }
                remove(r0Var);
                return r0Var;
            default:
                p pVar2 = (p) this.f6116b;
                r0 r0Var2 = pVar2.f6112b;
                if (r0Var2 == pVar2) {
                    return null;
                }
                remove(r0Var2);
                return r0Var2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f6115a) {
            case 0:
                r0 r0Var = (r0) obj;
                r0 previousInAccessQueue = r0Var.getPreviousInAccessQueue();
                r0 nextInAccessQueue = r0Var.getNextInAccessQueue();
                Logger logger = m0.B;
                previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
                r0Var.setNextInAccessQueue(localCache$NullEntry);
                r0Var.setPreviousInAccessQueue(localCache$NullEntry);
                return nextInAccessQueue != localCache$NullEntry;
            default:
                r0 r0Var2 = (r0) obj;
                r0 previousInWriteQueue = r0Var2.getPreviousInWriteQueue();
                r0 nextInWriteQueue = r0Var2.getNextInWriteQueue();
                Logger logger2 = m0.B;
                previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                LocalCache$NullEntry localCache$NullEntry2 = LocalCache$NullEntry.INSTANCE;
                r0Var2.setNextInWriteQueue(localCache$NullEntry2);
                r0Var2.setPreviousInWriteQueue(localCache$NullEntry2);
                return nextInWriteQueue != localCache$NullEntry2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f6115a) {
            case 0:
                p pVar = (p) this.f6116b;
                int i9 = 0;
                for (r0 nextInAccessQueue = pVar.f6112b; nextInAccessQueue != pVar; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                    i9++;
                }
                return i9;
            default:
                p pVar2 = (p) this.f6116b;
                int i10 = 0;
                for (r0 nextInWriteQueue = pVar2.f6112b; nextInWriteQueue != pVar2; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                    i10++;
                }
                return i10;
        }
    }
}
