package androidx.window.layout.adapter.sidecar;

import androidx.window.layout.WindowLayoutInfo;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SidecarWindowBackend.WindowLayoutChangeCallbackWrapper f2568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WindowLayoutInfo f2569b;

    public /* synthetic */ b(SidecarWindowBackend.WindowLayoutChangeCallbackWrapper windowLayoutChangeCallbackWrapper, WindowLayoutInfo windowLayoutInfo) {
        this.f2568a = windowLayoutChangeCallbackWrapper;
        this.f2569b = windowLayoutInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SidecarWindowBackend.WindowLayoutChangeCallbackWrapper this$0 = this.f2568a;
        j.g(this$0, "this$0");
        WindowLayoutInfo newLayoutInfo = this.f2569b;
        j.g(newLayoutInfo, "$newLayoutInfo");
        this$0.c.accept(newLayoutInfo);
    }
}
