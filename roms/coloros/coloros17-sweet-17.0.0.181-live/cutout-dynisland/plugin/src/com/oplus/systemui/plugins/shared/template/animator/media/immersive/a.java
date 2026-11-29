package com.oplus.systemui.plugins.shared.template.animator.media.immersive;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.oplus.systemui.plugins.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i, com.oplus.systemui.plugins.shared.template.animator.immersive.c {
    public final /* synthetic */ int b;
    public final View c;

    public a(int i, View lyricView) {
        this.b = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(lyricView, "lyricView");
                this.c = lyricView;
                break;
            default:
                Intrinsics.checkNotNullParameter(lyricView, "albumView");
                this.c = lyricView;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.media.immersive.i
    public com.oplus.systemui.plugins.shared.template.animator.spring.e a(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        com.oplus.systemui.plugins.shared.template.animator.spring.b bVar;
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.c;
        boolean z = view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0;
        com.oplus.systemui.plugins.shared.template.animator.spring.f fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, null, Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, z ? Float.valueOf(view.getMeasuredWidth()) : null, z ? Float.valueOf(view.getMeasuredHeight()) : null, 6);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Intrinsics.checkNotNullParameter(context2, "context");
        float measuredWidth = !context2.getResources().getBoolean(R.bool.config_qs_large_screen) ? view.getMeasuredWidth() * 0.8f : view.getMeasuredWidth() * 0.1f;
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        Intrinsics.checkNotNullParameter(context3, "context");
        com.oplus.systemui.plugins.shared.template.animator.spring.f fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(200.0f), Float.valueOf(measuredWidth), Float.valueOf(!context3.getResources().getBoolean(R.bool.config_qs_large_screen) ? view.getMeasuredHeight() * 0.4f : view.getMeasuredHeight() * 0.1f));
        boolean z2 = context.g;
        if (z2) {
            fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254);
        }
        Context context4 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context4)) {
            bVar = com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context4) ? com.oplus.systemui.plugins.shared.template.animator.media.common.a.q : com.oplus.systemui.plugins.shared.template.animator.media.common.a.r;
        } else {
            bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.f;
        }
        if (z2) {
            fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254);
        }
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar, bVar, fVar2);
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e b(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        com.oplus.systemui.plugins.shared.template.animator.spring.b bVar;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                View view = this.c;
                boolean z = view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0;
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, null, Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, z ? Float.valueOf(view.getMeasuredWidth()) : null, z ? Float.valueOf(view.getMeasuredHeight()) : null, 6);
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Intrinsics.checkNotNullParameter(context2, "context");
                float measuredWidth = !context2.getResources().getBoolean(R.bool.config_qs_large_screen) ? view.getMeasuredWidth() * 0.8f : view.getMeasuredWidth() * 0.1f;
                Context context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                Intrinsics.checkNotNullParameter(context3, "context");
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(200.0f), Float.valueOf(measuredWidth), Float.valueOf(!context3.getResources().getBoolean(R.bool.config_qs_large_screen) ? view.getMeasuredHeight() * 0.4f : view.getMeasuredHeight() * 0.1f));
                boolean z2 = context.h;
                if (z2) {
                    fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
                }
                Context context4 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context4)) {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context4) ? com.oplus.systemui.plugins.shared.template.animator.media.common.a.q : com.oplus.systemui.plugins.shared.template.animator.media.common.a.r;
                } else {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.f;
                }
                if (z2) {
                    fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254);
                }
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar, bVar, fVar2);
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, null, null, 194), com.oplus.systemui.plugins.shared.template.animator.media.common.a.h, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, Float.valueOf(context.d.centerY() - com.heytap.log.strategy.f.t(this.c)), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(200.0f), null, null, 194));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0145  */
    /* JADX WARN: Code duplicated, block: B:38:0x015f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0179  */
    /* JADX WARN: Code duplicated, block: B:42:0x0188  */
    /* JADX WARN: Code duplicated, block: B:43:0x018b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0191  */
    /* JADX WARN: Code duplicated, block: B:46:0x0194  */
    /* JADX WARN: Code duplicated, block: B:48:0x0198  */
    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e e(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        com.oplus.systemui.plugins.shared.template.animator.spring.f fVar;
        Float f;
        Float fValueOf;
        Context context2;
        boolean z;
        com.oplus.systemui.plugins.shared.template.animator.spring.f fVar2;
        Context context3;
        com.oplus.systemui.plugins.shared.template.animator.spring.b bVar;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                View view = this.c;
                boolean z2 = view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0;
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar3 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(view.getMeasuredWidth()), Float.valueOf(view.getMeasuredHeight()));
                Float fValueOf2 = Float.valueOf(0.0f);
                Float fValueOf3 = Float.valueOf(0.6f);
                Float fValueOf4 = Float.valueOf(0.6f);
                Float fValueOf5 = null;
                Float fValueOf6 = com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(200.0f) : null;
                Context context4 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                Intrinsics.checkNotNullParameter(context4, "context");
                if (context4.getResources().getBoolean(R.bool.config_qs_large_screen) || !z2) {
                    if (z2) {
                        fValueOf = Float.valueOf(view.getMeasuredWidth() * 0.1f);
                    } else {
                        f = null;
                    }
                    context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    if (context2.getResources().getBoolean(R.bool.config_qs_large_screen) && z2) {
                        fValueOf5 = Float.valueOf(view.getMeasuredHeight() * 0.4f);
                    } else if (z2) {
                        fValueOf5 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
                    }
                    fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, null, fValueOf3, fValueOf4, fValueOf6, f, fValueOf5, 6);
                    z = context.h;
                    if (z) {
                        fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
                    } else {
                        fVar2 = fVar;
                    }
                    context3 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    if (!com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context3)) {
                        bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.g;
                    } else if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context3)) {
                        bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.u;
                    } else {
                        bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.v;
                    }
                    if (z) {
                        fVar3 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254);
                    }
                    return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar2, bVar, fVar3);
                }
                fValueOf = Float.valueOf(view.getMeasuredWidth() * 0.8f);
                f = fValueOf;
                context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Intrinsics.checkNotNullParameter(context2, "context");
                if (context2.getResources().getBoolean(R.bool.config_qs_large_screen)) {
                    if (z2) {
                        fValueOf5 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
                    }
                } else if (z2) {
                    fValueOf5 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
                }
                fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, null, fValueOf3, fValueOf4, fValueOf6, f, fValueOf5, 6);
                z = context.h;
                if (z) {
                    fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
                } else {
                    fVar2 = fVar;
                }
                context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                if (!com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context3)) {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.g;
                } else if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context3)) {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.u;
                } else {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.v;
                }
                if (z) {
                    fVar3 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254);
                }
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar2, bVar, fVar3);
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, Float.valueOf(context.d.centerY() - com.heytap.log.strategy.f.t(this.c)), Float.valueOf(0.6f), Float.valueOf(0.6f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(200.0f) : null, null, null, 194), com.oplus.systemui.plugins.shared.template.animator.media.common.a.g, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), null, null, 194));
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0154  */
    /* JADX WARN: Code duplicated, block: B:46:0x0181  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b2  */
    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e g(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        Float f;
        Float fValueOf;
        Context context2;
        com.oplus.systemui.plugins.shared.template.animator.spring.f fVar;
        boolean z;
        Context context3;
        com.oplus.systemui.plugins.shared.template.animator.spring.b bVar;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                View view = this.c;
                boolean z2 = view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0;
                Float fValueOf2 = null;
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, Float.valueOf(view.getMeasuredWidth()), Float.valueOf(view.getMeasuredHeight()));
                Context context4 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                boolean zA = com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context4);
                Rect rect = context.c;
                float fCenterX = zA ? rect.centerX() - com.heytap.log.strategy.f.s(view) : 0.0f;
                float fCenterY = rect.centerY() - com.heytap.log.strategy.f.t(view);
                Float fValueOf3 = com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(200.0f) : null;
                Context context5 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context5) || !z2) {
                    if (z2) {
                        fValueOf = Float.valueOf(view.getMeasuredWidth() * 0.1f);
                    } else {
                        f = null;
                    }
                    context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context2) && z2) {
                        fValueOf2 = Float.valueOf(view.getMeasuredHeight() * 0.2f);
                    } else if (z2) {
                        fValueOf2 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
                    }
                    fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(fCenterX), Float.valueOf(fCenterY), Float.valueOf(0.6f), Float.valueOf(0.6f), fValueOf3, f, fValueOf2);
                    z = context.h;
                    if (z) {
                        fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
                    }
                    context3 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    if (!com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context3)) {
                        bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.e;
                    } else if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context3)) {
                        bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.m;
                    } else {
                        bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.o;
                    }
                    if (z) {
                        fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254);
                    }
                    return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar, bVar, fVar2);
                }
                fValueOf = Float.valueOf(view.getMeasuredWidth() * 0.4f);
                f = fValueOf;
                context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context2)) {
                    if (z2) {
                        fValueOf2 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
                    }
                } else if (z2) {
                    fValueOf2 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
                }
                fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(fCenterX), Float.valueOf(fCenterY), Float.valueOf(0.6f), Float.valueOf(0.6f), fValueOf3, f, fValueOf2);
                z = context.h;
                if (z) {
                    fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
                }
                context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                if (!com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context3)) {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.e;
                } else if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context3)) {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.m;
                } else {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.o;
                }
                if (z) {
                    fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254);
                }
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar, bVar, fVar2);
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, Float.valueOf(context.c.centerY() - com.heytap.log.strategy.f.t(this.c)), Float.valueOf(0.1f), Float.valueOf(0.1f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(200.0f) : null, null, null, 194), com.oplus.systemui.plugins.shared.template.animator.media.common.a.e, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), null, null, 194));
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e h(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                View view = this.c;
                float measuredHeight = view.getMeasuredHeight();
                int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.media_card_immersive_container_padding_top);
                Float fValueOf = Float.valueOf(1.0f);
                Float fValueOf2 = Float.valueOf(0.0f);
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, fValueOf2, fValueOf, fValueOf, null, null, null, 226);
                Float fValueOf3 = Float.valueOf(((-measuredHeight) * 0.45f) - dimensionPixelSize);
                Float fValueOf4 = Float.valueOf(0.1f);
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, fValueOf3, fValueOf4, fValueOf4, null, null, null, 226);
                boolean z = context.h;
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar3 = z ? new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255) : fVar2;
                com.oplus.systemui.plugins.shared.template.animator.spring.b bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.y;
                if (z) {
                    fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, null, null, null, null, null, null, 254);
                }
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar3, bVar, fVar);
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                Float fValueOf5 = Float.valueOf(0.0f);
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar4 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf5, null, Float.valueOf(com.heytap.log.strategy.f.t(this.c) / 1.5f), null, null, null, null, null, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                Float fValueOf6 = Float.valueOf(1.0f);
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf6, null, fValueOf5, fValueOf6, fValueOf6, null, null, null, 226), com.oplus.systemui.plugins.shared.template.animator.media.common.a.A, fVar4);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e i(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                float f = (-this.c.getMeasuredHeight()) * 0.45f;
                Float fValueOf = Float.valueOf(0.0f);
                Float fValueOf2 = Float.valueOf(f);
                Float fValueOf3 = Float.valueOf(0.1f);
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, fValueOf2, fValueOf3, fValueOf3, null, null, null, 226);
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, fValueOf, Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? fValueOf : null, null, null, 194);
                boolean z = context.h;
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar3 = z ? new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255) : fVar2;
                com.oplus.systemui.plugins.shared.template.animator.spring.b bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.z;
                if (z) {
                    fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf, null, null, null, null, null, null, null, 254);
                }
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar3, bVar, fVar);
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254), com.oplus.systemui.plugins.shared.template.animator.media.common.a.B, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, null, null, null, null, null, null, 254));
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:30:0x010c  */
    /* JADX WARN: Code duplicated, block: B:33:0x011b  */
    /* JADX WARN: Code duplicated, block: B:34:0x011e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0124  */
    /* JADX WARN: Code duplicated, block: B:37:0x0127  */
    /* JADX WARN: Code duplicated, block: B:39:0x012b  */
    @Override // com.oplus.systemui.plugins.shared.template.animator.media.immersive.i
    public com.oplus.systemui.plugins.shared.template.animator.spring.e j(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        com.oplus.systemui.plugins.shared.template.animator.spring.f fVar;
        Float f;
        Float fValueOf;
        Context context2;
        boolean z;
        com.oplus.systemui.plugins.shared.template.animator.spring.f fVar2;
        Context context3;
        com.oplus.systemui.plugins.shared.template.animator.spring.b bVar;
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.c;
        boolean z2 = view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0;
        com.oplus.systemui.plugins.shared.template.animator.spring.f fVar3 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(view.getMeasuredWidth()), Float.valueOf(view.getMeasuredHeight()));
        Float fValueOf2 = Float.valueOf(0.0f);
        Float fValueOf3 = Float.valueOf(0.6f);
        Float fValueOf4 = Float.valueOf(0.6f);
        Float fValueOf5 = null;
        Float fValueOf6 = com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(200.0f) : null;
        Context context4 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        Intrinsics.checkNotNullParameter(context4, "context");
        if (context4.getResources().getBoolean(R.bool.config_qs_large_screen) || !z2) {
            if (z2) {
                fValueOf = Float.valueOf(view.getMeasuredWidth() * 0.1f);
            } else {
                f = null;
            }
            context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Intrinsics.checkNotNullParameter(context2, "context");
            if (context2.getResources().getBoolean(R.bool.config_qs_large_screen) && z2) {
                fValueOf5 = Float.valueOf(view.getMeasuredHeight() * 0.4f);
            } else if (z2) {
                fValueOf5 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
            }
            fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, null, fValueOf3, fValueOf4, fValueOf6, f, fValueOf5, 6);
            z = context.g;
            if (z) {
                fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
            } else {
                fVar2 = fVar;
            }
            context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            if (!com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context3)) {
                bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.g;
            } else if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context3)) {
                bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.u;
            } else {
                bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.v;
            }
            if (z) {
                fVar3 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
            }
            return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar2, bVar, fVar3);
        }
        fValueOf = Float.valueOf(view.getMeasuredWidth() * 0.8f);
        f = fValueOf;
        context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Intrinsics.checkNotNullParameter(context2, "context");
        if (context2.getResources().getBoolean(R.bool.config_qs_large_screen)) {
            if (z2) {
                fValueOf5 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
            }
        } else if (z2) {
            fValueOf5 = Float.valueOf(view.getMeasuredHeight() * 0.1f);
        }
        fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(fValueOf2, null, null, fValueOf3, fValueOf4, fValueOf6, f, fValueOf5, 6);
        z = context.g;
        if (z) {
            fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
        } else {
            fVar2 = fVar;
        }
        context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        if (!com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context3)) {
            bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.g;
        } else if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context3)) {
            bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.u;
        } else {
            bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.v;
        }
        if (z) {
            fVar3 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
        }
        return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar2, bVar, fVar3);
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.immersive.c
    public final com.oplus.systemui.plugins.shared.template.animator.spring.e k(com.oplus.systemui.plugins.shared.template.animator.immersive.d context) {
        com.oplus.systemui.plugins.shared.template.animator.spring.b bVar;
        switch (this.b) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                View view = this.c;
                boolean z = view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0;
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, z ? Float.valueOf(view.getMeasuredWidth()) : null, z ? Float.valueOf(view.getMeasuredHeight()) : null);
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                boolean zA = com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context2);
                Rect rect = context.c;
                float fCenterX = zA ? rect.centerX() - com.heytap.log.strategy.f.s(view) : 0.0f;
                float fCenterY = rect.centerY() - com.heytap.log.strategy.f.t(view);
                Context context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                float measuredWidth = !com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context3) ? view.getMeasuredWidth() * 0.4f : view.getMeasuredWidth() * 0.1f;
                Context context4 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                com.oplus.systemui.plugins.shared.template.animator.spring.f fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), Float.valueOf(fCenterX), Float.valueOf(fCenterY), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(200.0f), Float.valueOf(measuredWidth), Float.valueOf(!com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context4) ? view.getMeasuredHeight() * 0.2f : 0.1f * view.getMeasuredHeight()));
                boolean z2 = context.h;
                if (z2) {
                    fVar = new com.oplus.systemui.plugins.shared.template.animator.spring.f(null, null, null, null, null, null, null, null, 255);
                }
                Context context5 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                if (com.oplus.systemui.plugins.shared.template.animator.immersive.b.b(context5)) {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.immersive.b.a(context5) ? com.oplus.systemui.plugins.shared.template.animator.media.common.a.j : com.oplus.systemui.plugins.shared.template.animator.media.common.a.k;
                } else {
                    bVar = com.oplus.systemui.plugins.shared.template.animator.media.common.a.d;
                }
                if (z2) {
                    fVar2 = new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, null, null, null, null, null, null, 254);
                }
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(fVar, bVar, fVar2);
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                return new com.oplus.systemui.plugins.shared.template.animator.spring.e(new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(1.0f), null, Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(1.0f), com.oplus.systemui.plugins.common.util.a.b() ? Float.valueOf(0.0f) : null, null, null, 194), com.oplus.systemui.plugins.shared.template.animator.media.common.a.i, new com.oplus.systemui.plugins.shared.template.animator.spring.f(Float.valueOf(0.0f), null, Float.valueOf(context.c.centerY() - com.heytap.log.strategy.f.t(this.c)), Float.valueOf(0.6f), Float.valueOf(0.6f), Float.valueOf(200.0f), null, null, 194));
        }
    }
}
