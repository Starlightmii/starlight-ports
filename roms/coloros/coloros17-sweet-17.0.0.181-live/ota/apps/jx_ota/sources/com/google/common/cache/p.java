package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
public final class p extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r0 f6112b;
    public r0 c;

    private final void a(long j2) {
    }

    private final void b(long j2) {
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public long getAccessTime() {
        switch (this.f6111a) {
            case 0:
                return Long.MAX_VALUE;
            default:
                return super.getAccessTime();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public r0 getNextInAccessQueue() {
        switch (this.f6111a) {
            case 0:
                return this.f6112b;
            default:
                return super.getNextInAccessQueue();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public r0 getNextInWriteQueue() {
        switch (this.f6111a) {
            case 1:
                return this.f6112b;
            default:
                return super.getNextInWriteQueue();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public r0 getPreviousInAccessQueue() {
        switch (this.f6111a) {
            case 0:
                return this.c;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public r0 getPreviousInWriteQueue() {
        switch (this.f6111a) {
            case 1:
                return this.c;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public long getWriteTime() {
        switch (this.f6111a) {
            case 1:
                return Long.MAX_VALUE;
            default:
                return super.getWriteTime();
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setAccessTime(long j2) {
        switch (this.f6111a) {
            case 0:
                break;
            default:
                super.setAccessTime(j2);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setNextInAccessQueue(r0 r0Var) {
        switch (this.f6111a) {
            case 0:
                this.f6112b = r0Var;
                break;
            default:
                super.setNextInAccessQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setNextInWriteQueue(r0 r0Var) {
        switch (this.f6111a) {
            case 1:
                this.f6112b = r0Var;
                break;
            default:
                super.setNextInWriteQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setPreviousInAccessQueue(r0 r0Var) {
        switch (this.f6111a) {
            case 0:
                this.c = r0Var;
                break;
            default:
                super.setPreviousInAccessQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setPreviousInWriteQueue(r0 r0Var) {
        switch (this.f6111a) {
            case 1:
                this.c = r0Var;
                break;
            default:
                super.setPreviousInWriteQueue(r0Var);
                break;
        }
    }

    @Override // com.google.common.cache.o, com.google.common.cache.r0
    public void setWriteTime(long j2) {
        switch (this.f6111a) {
            case 1:
                break;
            default:
                super.setWriteTime(j2);
                break;
        }
    }
}
