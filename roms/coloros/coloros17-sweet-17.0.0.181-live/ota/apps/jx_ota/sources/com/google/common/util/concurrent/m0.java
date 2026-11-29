package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6760a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6761b;
    public final Object c;

    public m0(n0 n0Var) {
        this.c = n0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        ((java.lang.Runnable) r9.f6761b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        com.google.common.util.concurrent.n0.f6762f.a().log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r9.f6761b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        r9.f6761b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            r9 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r9.c     // Catch: java.lang.Throwable -> L60
            com.google.common.util.concurrent.n0 r2 = (com.google.common.util.concurrent.n0) r2     // Catch: java.lang.Throwable -> L60
            java.util.ArrayDeque r2 = r2.f6764b     // Catch: java.lang.Throwable -> L60
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L60
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r9.c     // Catch: java.lang.Throwable -> L20
            com.google.common.util.concurrent.n0 r0 = (com.google.common.util.concurrent.n0) r0     // Catch: java.lang.Throwable -> L20
            com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r3 = r0.c     // Catch: java.lang.Throwable -> L20
            com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r4 = com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState.RUNNING     // Catch: java.lang.Throwable -> L20
            if (r3 != r4) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L1f
            java.lang.Thread r9 = java.lang.Thread.currentThread()
            r9.interrupt()
        L1f:
            return
        L20:
            r9 = move-exception
            goto L89
        L22:
            long r5 = r0.d     // Catch: java.lang.Throwable -> L20
            r7 = 1
            long r5 = r5 + r7
            r0.d = r5     // Catch: java.lang.Throwable -> L20
            r0.c = r4     // Catch: java.lang.Throwable -> L20
            r0 = 1
        L2c:
            java.lang.Object r3 = r9.c     // Catch: java.lang.Throwable -> L20
            com.google.common.util.concurrent.n0 r3 = (com.google.common.util.concurrent.n0) r3     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r3 = r3.f6764b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
            r9.f6761b = r3     // Catch: java.lang.Throwable -> L20
            if (r3 != 0) goto L4f
            java.lang.Object r9 = r9.c     // Catch: java.lang.Throwable -> L20
            com.google.common.util.concurrent.n0 r9 = (com.google.common.util.concurrent.n0) r9     // Catch: java.lang.Throwable -> L20
            com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r0 = com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState.IDLE     // Catch: java.lang.Throwable -> L20
            r9.c = r0     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L4e
            java.lang.Thread r9 = java.lang.Thread.currentThread()
            r9.interrupt()
        L4e:
            return
        L4f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L60
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r9.f6761b     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r3.run()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
        L5d:
            r9.f6761b = r2     // Catch: java.lang.Throwable -> L60
            goto L2
        L60:
            r9 = move-exception
            goto L8b
        L62:
            r0 = move-exception
            goto L86
        L64:
            r3 = move-exception
            com.google.common.util.concurrent.c0 r4 = com.google.common.util.concurrent.n0.f6762f     // Catch: java.lang.Throwable -> L62
            java.util.logging.Logger r4 = r4.a()     // Catch: java.lang.Throwable -> L62
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L62
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62
            r6.<init>()     // Catch: java.lang.Throwable -> L62
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L62
            java.lang.Object r7 = r9.f6761b     // Catch: java.lang.Throwable -> L62
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L62
            r6.append(r7)     // Catch: java.lang.Throwable -> L62
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L62
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L62
            goto L5d
        L86:
            r9.f6761b = r2     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L89:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r9     // Catch: java.lang.Throwable -> L60
        L8b:
            if (r1 == 0) goto L94
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L94:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.m0.a():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thTryInternalFastPathGetFailure;
        switch (this.f6760a) {
            case 0:
                try {
                    a();
                    return;
                } catch (Error e3) {
                    synchronized (((n0) this.c).f6764b) {
                        ((n0) this.c).c = SequentialExecutor$WorkerRunningState.IDLE;
                        throw e3;
                    }
                }
            default:
                d0 d0Var = (d0) this.f6761b;
                boolean z10 = d0Var instanceof b7.a;
                v vVar = (v) this.c;
                if (z10 && (thTryInternalFastPathGetFailure = ((b7.a) d0Var).tryInternalFastPathGetFailure()) != null) {
                    vVar.onFailure(thTryInternalFastPathGetFailure);
                    return;
                }
                try {
                    com.google.common.base.y.s(d0Var.isDone(), "Future was expected to be done: %s", d0Var);
                    vVar.onSuccess(w.c(d0Var));
                    return;
                } catch (ExecutionException e10) {
                    vVar.onFailure(e10.getCause());
                    return;
                } catch (Throwable th) {
                    vVar.onFailure(th);
                    return;
                }
        }
    }

    public final String toString() {
        switch (this.f6760a) {
            case 0:
                Runnable runnable = (Runnable) this.f6761b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                return "SequentialExecutorWorker{state=" + ((n0) this.c).c + "}";
            default:
                com.coui.appcompat.poplist.d dVarE = com.google.common.base.y.E(this);
                com.google.common.reflect.w wVar = new com.google.common.reflect.w(3);
                ((com.google.common.reflect.w) dVarE.f3968e).d = wVar;
                dVarE.f3968e = wVar;
                wVar.f6708b = (v) this.c;
                return dVarE.toString();
        }
    }

    public m0(d0 d0Var, v vVar) {
        this.f6761b = d0Var;
        this.c = vVar;
    }
}
