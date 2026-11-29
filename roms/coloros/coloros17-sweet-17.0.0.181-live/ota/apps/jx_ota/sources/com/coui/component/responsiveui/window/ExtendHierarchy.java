package com.coui.component.responsiveui.window;

import android.content.Context;
import com.coui.component.responsiveui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/coui/component/responsiveui/window/ExtendHierarchy;", "", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ExtendHierarchy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dp f4888a = new Dp(280);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Dp f4889b = new Dp(360);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\t\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\f¢\u0006\u0004\b\u000b\u0010\rR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/coui/component/responsiveui/window/ExtendHierarchy$Companion;", "", "Landroid/content/Context;", "context", "Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;", "windowWidthSizeClass", "", "windowWidth", "", "parentWindowWidth", "(Landroid/content/Context;Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;I)F", "childWindowWidth", "Lcom/coui/component/responsiveui/unit/Dp;", "(Lcom/coui/component/responsiveui/window/WindowWidthSizeClass;Lcom/coui/component/responsiveui/unit/Dp;)Lcom/coui/component/responsiveui/unit/Dp;", "EXPANDED_EXTEND_HIERARCHY_PARENT_WIDTH", "Lcom/coui/component/responsiveui/unit/Dp;", "MEDIUM_EXTEND_HIERARCHY_PARENT_WIDTH", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(f fVar) {
        }

        public final float childWindowWidth(Context context, WindowWidthSizeClass windowWidthSizeClass, int windowWidth) {
            j.g(context, "context");
            j.g(windowWidthSizeClass, "windowWidthSizeClass");
            return windowWidth - parentWindowWidth(context, windowWidthSizeClass, windowWidth);
        }

        public final float parentWindowWidth(Context context, WindowWidthSizeClass windowWidthSizeClass, int windowWidth) {
            j.g(context, "context");
            j.g(windowWidthSizeClass, "windowWidthSizeClass");
            if (windowWidthSizeClass.equals(WindowWidthSizeClass.Medium)) {
                return ExtendHierarchy.f4888a.toPixel(context);
            }
            return windowWidthSizeClass.equals(WindowWidthSizeClass.Expanded) ? ExtendHierarchy.f4889b.toPixel(context) : windowWidth;
        }

        public final Dp childWindowWidth(WindowWidthSizeClass windowWidthSizeClass, Dp windowWidth) {
            j.g(windowWidthSizeClass, "windowWidthSizeClass");
            j.g(windowWidth, "windowWidth");
            return windowWidth.minus(parentWindowWidth(windowWidthSizeClass, windowWidth));
        }

        public final Dp parentWindowWidth(WindowWidthSizeClass windowWidthSizeClass, Dp windowWidth) {
            j.g(windowWidthSizeClass, "windowWidthSizeClass");
            j.g(windowWidth, "windowWidth");
            if (windowWidthSizeClass.equals(WindowWidthSizeClass.Medium)) {
                return ExtendHierarchy.f4888a;
            }
            return windowWidthSizeClass.equals(WindowWidthSizeClass.Expanded) ? ExtendHierarchy.f4889b : windowWidth;
        }
    }
}
