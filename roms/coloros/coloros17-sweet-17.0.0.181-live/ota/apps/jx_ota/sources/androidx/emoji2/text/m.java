package androidx.emoji2.text;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1568a;

    public m(Context context, int i9) {
        switch (i9) {
            case 1:
                this.f1568a = context;
                break;
            default:
                this.f1568a = context.getApplicationContext();
                break;
        }
    }

    @Override // androidx.emoji2.text.i
    public void a(kotlin.reflect.w wVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new k(this, 0, wVar, threadPoolExecutor));
    }
}
