package com.coui.component.responsiveui.status;

import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import com.coui.component.responsiveui.ResponsiveUILog;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class FoldingStateUtil {
    public static final FoldingStateUtil INSTANCE = new FoldingStateUtil();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4157a;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4157a = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("FoldingStateUtil", 3);
    }

    public static final FoldingState getFoldingState(Context context) {
        FoldingState foldingState;
        i.e(context, "context");
        int i7 = Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1);
        if (i7 != 0) {
            foldingState = i7 != 1 ? FoldingState.UNKNOWN : FoldingState.UNFOLD;
        } else {
            foldingState = FoldingState.FOLD;
        }
        if (f4157a) {
            Log.d("FoldingStateUtil", "[getFoldingState]: " + foldingState);
        }
        return foldingState;
    }

    public static final void registerFoldingStateObserver(Context context, ContentObserver contentObserver) {
        i.e(context, "context");
        i.e(contentObserver, "observer");
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, contentObserver);
    }

    public static final void unregisterFoldingStateObserver(Context context, ContentObserver contentObserver) {
        i.e(context, "context");
        i.e(contentObserver, "observer");
        context.getContentResolver().unregisterContentObserver(contentObserver);
    }
}
