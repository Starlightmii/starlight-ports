package androidx.emoji2.text;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (i.f1383k != null) {
                i.a().c();
            }
        } finally {
            Trace.endSection();
        }
    }
}
