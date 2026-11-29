package com.coui.component.responsiveui.status;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import com.coui.component.responsiveui.ResponsiveUILog;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/coui/component/responsiveui/status/FoldingStateUtil;", "", "Landroid/content/Context;", "context", "Landroid/database/ContentObserver;", "observer", "Lkotlin/n;", "registerFoldingStateObserver", "(Landroid/content/Context;Landroid/database/ContentObserver;)V", "unregisterFoldingStateObserver", "Lcom/coui/component/responsiveui/status/FoldingState;", "getFoldingState", "(Landroid/content/Context;)Lcom/coui/component/responsiveui/status/FoldingState;", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FoldingStateUtil {
    public static final FoldingStateUtil INSTANCE = new FoldingStateUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4878a;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4878a = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("FoldingStateUtil", 3);
    }

    public static final FoldingState getFoldingState(Context context) {
        FoldingState foldingState;
        j.g(context, "context");
        int i9 = Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1);
        if (i9 != 0) {
            foldingState = i9 != 1 ? FoldingState.UNKNOWN : FoldingState.UNFOLD;
        } else {
            foldingState = FoldingState.FOLD;
        }
        if (f4878a) {
            Log.d("FoldingStateUtil", "[getFoldingState]: " + foldingState);
        }
        return foldingState;
    }

    public static final void registerFoldingStateObserver(Context context, ContentObserver observer) {
        j.g(context, "context");
        j.g(observer, "observer");
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, observer);
    }

    public static final void unregisterFoldingStateObserver(Context context, ContentObserver observer) {
        j.g(context, "context");
        j.g(observer, "observer");
        context.getContentResolver().unregisterContentObserver(observer);
    }
}
