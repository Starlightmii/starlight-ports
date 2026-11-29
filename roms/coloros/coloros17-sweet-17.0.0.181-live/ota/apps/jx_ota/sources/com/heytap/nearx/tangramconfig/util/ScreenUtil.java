package com.heytap.nearx.tangramconfig.util;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.device.CommonConditions;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/util/ScreenUtil;", "", "()V", "getExResolution", "Lcom/heytap/nearx/tangramconfig/device/CommonConditions;", "context", "Landroid/content/Context;", "getResolution", "", "getScreenHeight", "", "getScreenWidth", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ScreenUtil {
    public static final ScreenUtil INSTANCE = new ScreenUtil();

    private ScreenUtil() {
    }

    public final CommonConditions getExResolution(Context context) {
        int i9;
        int i10;
        j.g(context, "context");
        int screenWidth = getScreenWidth(context);
        int screenHeight = getScreenHeight(context);
        if (context.getResources().getConfiguration().orientation != 2) {
            i10 = screenHeight;
            i9 = screenWidth;
        } else {
            i9 = screenHeight;
            i10 = screenWidth;
        }
        return new CommonConditions(i9, i10, null, 4, null);
    }

    public final String getResolution(Context context) {
        j.g(context, "context");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getScreenWidth(context));
        sb2.append(':');
        sb2.append(getScreenHeight(context));
        return sb2.toString();
    }

    public final int getScreenHeight(Context context) {
        j.g(context, "context");
        Object systemService = context.getSystemService("window");
        j.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        j.f(defaultDisplay, "windowManager.getDefaultDisplay()");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public final int getScreenWidth(Context context) {
        j.g(context, "context");
        Object systemService = context.getSystemService("window");
        j.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        j.f(defaultDisplay, "windowManager.getDefaultDisplay()");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }
}
