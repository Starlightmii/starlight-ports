package com.heytap.webview.extension.theme;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/webview/extension/theme/ThreadUtil;", "", "<init>", "()V", "", "delayMillis", "Lkotlin/Function0;", "Lkotlin/n;", "work", "postToUIThread", "(JLsf/a;)V", "Landroid/os/Handler;", "uiHandler", "Landroid/os/Handler;", "lib_webtheme_release"}, k = 1, mv = {1, 4, 0})
public final class ThreadUtil {
    public static final ThreadUtil INSTANCE = new ThreadUtil();
    private static final Handler uiHandler = new Handler(Looper.getMainLooper());

    private ThreadUtil() {
    }

    public static /* synthetic */ void postToUIThread$default(ThreadUtil threadUtil, long j2, a aVar, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            j2 = 0;
        }
        threadUtil.postToUIThread(j2, aVar);
    }

    public final void postToUIThread(long delayMillis, final a work) {
        j.h(work, "work");
        uiHandler.postDelayed(new Runnable() { // from class: com.heytap.webview.extension.theme.ThreadUtil$sam$java_lang_Runnable$0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                j.c(work.mo43invoke(), "invoke(...)");
            }
        }, delayMillis);
    }
}
