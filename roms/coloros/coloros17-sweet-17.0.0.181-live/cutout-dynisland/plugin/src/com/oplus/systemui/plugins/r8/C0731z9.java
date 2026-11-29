package com.oplus.systemui.plugins.r8;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.z9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0731z9 extends AbstractC0423o8 {
    public final /* synthetic */ AbstractC0423o8 a1;
    public final /* synthetic */ ThreadPoolExecutor b1;

    public C0731z9(AbstractC0423o8 abstractC0423o8, ThreadPoolExecutor threadPoolExecutor) {
        this.a1 = abstractC0423o8;
        this.b1 = threadPoolExecutor;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0423o8
    public final void E(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b1;
        try {
            this.a1.E(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0423o8
    public final void F(R7 r7) {
        ThreadPoolExecutor threadPoolExecutor = this.b1;
        try {
            this.a1.F(r7);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
