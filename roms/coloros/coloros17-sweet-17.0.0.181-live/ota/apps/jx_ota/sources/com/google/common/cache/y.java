package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
public final class y extends a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile long f6145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r0 f6146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r0 f6147h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Object obj, int i9, r0 r0Var, int i10) {
        super(obj, i9, r0Var);
        this.f6144e = i10;
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public long getAccessTime() {
        switch (this.f6144e) {
            case 0:
                return this.f6145f;
            default:
                return super.getAccessTime();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public r0 getNextInAccessQueue() {
        switch (this.f6144e) {
            case 0:
                return this.f6146g;
            default:
                return super.getNextInAccessQueue();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public r0 getNextInWriteQueue() {
        switch (this.f6144e) {
            case 1:
                return this.f6146g;
            default:
                return super.getNextInWriteQueue();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public r0 getPreviousInAccessQueue() {
        switch (this.f6144e) {
            case 0:
                return this.f6147h;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public r0 getPreviousInWriteQueue() {
        switch (this.f6144e) {
            case 1:
                return this.f6147h;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public long getWriteTime() {
        switch (this.f6144e) {
            case 1:
                return this.f6145f;
            default:
                return super.getWriteTime();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setAccessTime(long j2) {
        switch (this.f6144e) {
            case 0:
                this.f6145f = j2;
                break;
            default:
                super.setAccessTime(j2);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setNextInAccessQueue(r0 r0Var) {
        switch (this.f6144e) {
            case 0:
                this.f6146g = r0Var;
                break;
            default:
                super.setNextInAccessQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setNextInWriteQueue(r0 r0Var) {
        switch (this.f6144e) {
            case 1:
                this.f6146g = r0Var;
                break;
            default:
                super.setNextInWriteQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setPreviousInAccessQueue(r0 r0Var) {
        switch (this.f6144e) {
            case 0:
                this.f6147h = r0Var;
                break;
            default:
                super.setPreviousInAccessQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setPreviousInWriteQueue(r0 r0Var) {
        switch (this.f6144e) {
            case 1:
                this.f6147h = r0Var;
                break;
            default:
                super.setPreviousInWriteQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setWriteTime(long j2) {
        switch (this.f6144e) {
            case 1:
                this.f6145f = j2;
                break;
            default:
                super.setWriteTime(j2);
                break;
        }
    }
}
