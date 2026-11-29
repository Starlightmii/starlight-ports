package com.coui.component.responsiveui.window;

import android.content.Context;
import com.coui.component.responsiveui.unit.Dp;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class ExtendHierarchy {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Dp f4175a = new Dp(280);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Dp f4176b = new Dp(360);

    public static final class Companion {
        public Companion(f fVar) {
        }

        public final float childWindowWidth(Context context, WindowWidthSizeClass windowWidthSizeClass, int i7) {
            i.e(context, "context");
            i.e(windowWidthSizeClass, "windowWidthSizeClass");
            return i7 - parentWindowWidth(context, windowWidthSizeClass, i7);
        }

        public final float parentWindowWidth(Context context, WindowWidthSizeClass windowWidthSizeClass, int i7) {
            i.e(context, "context");
            i.e(windowWidthSizeClass, "windowWidthSizeClass");
            if (windowWidthSizeClass.equals(WindowWidthSizeClass.Medium)) {
                return ExtendHierarchy.f4175a.toPixel(context);
            }
            return windowWidthSizeClass.equals(WindowWidthSizeClass.Expanded) ? ExtendHierarchy.f4176b.toPixel(context) : i7;
        }

        public final Dp childWindowWidth(WindowWidthSizeClass windowWidthSizeClass, Dp dp) {
            i.e(windowWidthSizeClass, "windowWidthSizeClass");
            i.e(dp, "windowWidth");
            return dp.minus(parentWindowWidth(windowWidthSizeClass, dp));
        }

        public final Dp parentWindowWidth(WindowWidthSizeClass windowWidthSizeClass, Dp dp) {
            i.e(windowWidthSizeClass, "windowWidthSizeClass");
            i.e(dp, "windowWidth");
            if (windowWidthSizeClass.equals(WindowWidthSizeClass.Medium)) {
                return ExtendHierarchy.f4175a;
            }
            return windowWidthSizeClass.equals(WindowWidthSizeClass.Expanded) ? ExtendHierarchy.f4176b : dp;
        }
    }
}
