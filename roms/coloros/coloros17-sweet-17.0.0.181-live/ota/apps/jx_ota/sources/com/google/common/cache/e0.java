package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends g0 {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f6056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r0 f6057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r0 f6058g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(ReferenceQueue referenceQueue, Object obj, int i9, r0 r0Var, int i10) {
        super(i9, r0Var, obj, referenceQueue);
        this.d = i10;
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public long getAccessTime() {
        switch (this.d) {
            case 0:
                return this.f6056e;
            default:
                return super.getAccessTime();
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public r0 getNextInAccessQueue() {
        switch (this.d) {
            case 0:
                return this.f6057f;
            default:
                return super.getNextInAccessQueue();
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public r0 getNextInWriteQueue() {
        switch (this.d) {
            case 1:
                return this.f6057f;
            default:
                return super.getNextInWriteQueue();
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public r0 getPreviousInAccessQueue() {
        switch (this.d) {
            case 0:
                return this.f6058g;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public r0 getPreviousInWriteQueue() {
        switch (this.d) {
            case 1:
                return this.f6058g;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public long getWriteTime() {
        switch (this.d) {
            case 1:
                return this.f6056e;
            default:
                return super.getWriteTime();
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public void setAccessTime(long j2) {
        switch (this.d) {
            case 0:
                this.f6056e = j2;
                break;
            default:
                super.setAccessTime(j2);
                break;
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public void setNextInAccessQueue(r0 r0Var) {
        switch (this.d) {
            case 0:
                this.f6057f = r0Var;
                break;
            default:
                super.setNextInAccessQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public void setNextInWriteQueue(r0 r0Var) {
        switch (this.d) {
            case 1:
                this.f6057f = r0Var;
                break;
            default:
                super.setNextInWriteQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public void setPreviousInAccessQueue(r0 r0Var) {
        switch (this.d) {
            case 0:
                this.f6058g = r0Var;
                break;
            default:
                super.setPreviousInAccessQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public void setPreviousInWriteQueue(r0 r0Var) {
        switch (this.d) {
            case 1:
                this.f6058g = r0Var;
                break;
            default:
                super.setPreviousInWriteQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.g0, com.google.common.cache.r0
    public void setWriteTime(long j2) {
        switch (this.d) {
            case 1:
                this.f6056e = j2;
                break;
            default:
                super.setWriteTime(j2);
                break;
        }
    }
}
