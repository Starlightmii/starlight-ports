package com.oplus.systemui.plugins.r8;

import android.os.Trace;

/* JADX INFO: loaded from: classes2.dex */
public final class A9 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (C0675x9.j != null) {
                C0675x9.a().c();
            }
        } finally {
            Trace.endSection();
        }
    }
}
