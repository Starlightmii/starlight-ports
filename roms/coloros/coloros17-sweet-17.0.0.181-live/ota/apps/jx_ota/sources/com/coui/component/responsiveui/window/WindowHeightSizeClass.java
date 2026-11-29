package com.coui.component.responsiveui.window;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.view.e;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.coui.component.responsiveui.breakpoints.Breakpoints;
import com.coui.component.responsiveui.unit.Dp;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "", "", "toString", "()Ljava/lang/String;", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WindowHeightSizeClass {
    public static final WindowHeightSizeClass Compact;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final WindowHeightSizeClass Expanded;
    public static final WindowHeightSizeClass Medium;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f4892b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4893a;

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4892b = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowSizeClass", 3);
        Compact = new WindowHeightSizeClass("Compact");
        Medium = new WindowHeightSizeClass("Medium");
        Expanded = new WindowHeightSizeClass("Expanded");
    }

    public WindowHeightSizeClass(String str) {
        this.f4893a = str;
    }

    public String toString() {
        return e.p(new StringBuilder(), this.f4893a, " window base-height");
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/coui/component/responsiveui/window/WindowHeightSizeClass$Companion;", "", "Lcom/coui/component/responsiveui/unit/Dp;", Fields.HEIGHT_FIELD, "Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "fromHeight", "(Lcom/coui/component/responsiveui/unit/Dp;)Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "Landroid/content/Context;", "context", "", "(Landroid/content/Context;I)Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "", "heightDp", "_hide_fromHeight", "(F)Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "Compact", "Lcom/coui/component/responsiveui/window/WindowHeightSizeClass;", "", "DEBUG", "Z", "Expanded", "Medium", "", "TAG", "Ljava/lang/String;", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(f fVar) {
        }

        public final WindowHeightSizeClass _hide_fromHeight(float heightDp) {
            if (heightDp < Breakpoints.BP_MEDIUM_WINDOW_BASE_HEIGHT.getValue()) {
                return WindowHeightSizeClass.Compact;
            }
            return heightDp < Breakpoints.BP_EXPANDED_WINDOW_BASE_HEIGHT.getValue() ? WindowHeightSizeClass.Medium : WindowHeightSizeClass.Expanded;
        }

        public final WindowHeightSizeClass fromHeight(Dp height) {
            j.g(height, "height");
            if (WindowHeightSizeClass.f4892b) {
                Log.d("WindowHeightSizeClass", "[fromHeight] height : " + height);
            }
            if (height.getValue() >= 0.0f) {
                return _hide_fromHeight(height.getValue());
            }
            Log.e("WindowHeightSizeClass", "height :" + height.getValue() + " and Build.VERSION.SDK_INT:" + Build.VERSION.SDK_INT);
            return WindowHeightSizeClass.Compact;
        }

        public final WindowHeightSizeClass fromHeight(Context context, int height) {
            j.g(context, "context");
            if (WindowHeightSizeClass.f4892b) {
                Log.d("WindowHeightSizeClass", "[fromHeight] height : " + height + " pixel");
            }
            if (height < 0) {
                StringBuilder sbR = e.r(height, "height :", " and Build.VERSION.SDK_INT:");
                sbR.append(Build.VERSION.SDK_INT);
                Log.e("WindowHeightSizeClass", sbR.toString());
                return WindowHeightSizeClass.Compact;
            }
            return _hide_fromHeight(height / context.getResources().getDisplayMetrics().density);
        }
    }
}
