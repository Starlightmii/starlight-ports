package com.coui.appcompat.toolbar;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a-\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\t\u001a\u00020\u0000*\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/coui/appcompat/toolbar/AppBarBlurParams;", "", "owner", "Lkotlin/Function1;", "Lkotlin/n;", "listener", "observe", "(Lcom/coui/appcompat/toolbar/AppBarBlurParams;Ljava/lang/Object;Lsf/b;)V", "Lcom/coui/appcompat/toolbar/AppBarBlurParams$Companion;", "get", "(Lcom/coui/appcompat/toolbar/AppBarBlurParams$Companion;)Lcom/coui/appcompat/toolbar/AppBarBlurParams;", "", "instanceKey", "customServerName", "(Lcom/coui/appcompat/toolbar/AppBarBlurParams$Companion;Ljava/lang/String;Ljava/lang/String;)Lcom/coui/appcompat/toolbar/AppBarBlurParams;", "appBarBlurParamsDefault", "Lcom/coui/appcompat/toolbar/AppBarBlurParams;", "coui-support-toolbar_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class AppBarBlurParamsExtKt {
    private static final AppBarBlurParams appBarBlurParamsDefault = new AppBarBlurParams(30.0f, 0.0f, 3.0f, 0.0f, 0.4f, 1.0f, 0.0f, 0.7f, 1.0f, 50.0f, 0.8f);

    public static final AppBarBlurParams get(AppBarBlurParams.Companion companion) {
        kotlin.jvm.internal.j.g(companion, "<this>");
        return appBarBlurParamsDefault;
    }

    public static /* synthetic */ AppBarBlurParams get$default(AppBarBlurParams.Companion companion, String str, String str2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str2 = null;
        }
        return get(companion, str, str2);
    }

    public static final void observe(AppBarBlurParams appBarBlurParams, Object owner, sf.b listener) {
        kotlin.jvm.internal.j.g(appBarBlurParams, "<this>");
        kotlin.jvm.internal.j.g(owner, "owner");
        kotlin.jvm.internal.j.g(listener, "listener");
    }

    public static final AppBarBlurParams get(AppBarBlurParams.Companion companion, String instanceKey, String str) {
        kotlin.jvm.internal.j.g(companion, "<this>");
        kotlin.jvm.internal.j.g(instanceKey, "instanceKey");
        return appBarBlurParamsDefault;
    }
}
