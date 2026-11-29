package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RenderEffect;
import android.graphics.Typeface;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Kp;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class LyricsRecyclerView extends RecyclerView {
    public static final InterfaceC0206ge A = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(16));
    public static final InterfaceC0206ge B = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(17));
    public static Typeface C;
    public static Typeface D;
    public final n b;
    public int c;
    public final int d;
    public final int e;
    public final int f;
    public float g;
    public final Pair h;
    public final int i;
    public final int j;
    public final long k;
    public final i l;
    public final int m;
    public final float n;
    public final float o;
    public final float p;
    public final int q;
    public final float r;
    public boolean s;
    public final a t;
    public int u;
    public int v;
    public LyricsSwitchPhase w;
    public com.oplus.systemui.plugins.shared.template.section.model.media.h x;
    public final p y;
    public final h z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LyricsSwitchPhase {
        public static final LyricsSwitchPhase b;
        public static final LyricsSwitchPhase c;
        public static final LyricsSwitchPhase d;
        public static final /* synthetic */ LyricsSwitchPhase[] e;

        static {
            LyricsSwitchPhase lyricsSwitchPhase = new LyricsSwitchPhase("IDLE", 0);
            b = lyricsSwitchPhase;
            LyricsSwitchPhase lyricsSwitchPhase2 = new LyricsSwitchPhase("FADING_OUT", 1);
            c = lyricsSwitchPhase2;
            LyricsSwitchPhase lyricsSwitchPhase3 = new LyricsSwitchPhase("FADING_IN", 2);
            d = lyricsSwitchPhase3;
            LyricsSwitchPhase[] lyricsSwitchPhaseArr = {lyricsSwitchPhase, lyricsSwitchPhase2, lyricsSwitchPhase3};
            e = lyricsSwitchPhaseArr;
            kotlin.enums.a.a(lyricsSwitchPhaseArr);
        }

        public static LyricsSwitchPhase valueOf(String str) {
            return (LyricsSwitchPhase) Enum.valueOf(LyricsSwitchPhase.class, str);
        }

        public static LyricsSwitchPhase[] values() {
            return (LyricsSwitchPhase[]) e.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricsRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.d = -1;
        this.e = -1;
        Float fValueOf = Float.valueOf(0.0f);
        this.h = new Pair(fValueOf, fValueOf);
        this.k = -1L;
        this.r = 1.0f;
        this.w = LyricsSwitchPhase.b;
        this.y = new p(this);
        h hVar = new h();
        hVar.a = -1;
        hVar.b = -1;
        this.z = hVar;
        int[] LyricsRecyclerView = com.oplus.systemui.plugins.shared.a.e;
        Intrinsics.checkNotNullExpressionValue(LyricsRecyclerView, "LyricsRecyclerView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LyricsRecyclerView, 0, 0);
        this.d = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.e = typedArrayObtainStyledAttributes.getColor(5, -1);
        this.f = ((com.oplus.systemui.plugins.common.config.a.d() && getContext().getResources().getConfiguration().orientation == 1) || ((Boolean) com.oplus.systemui.plugins.common.config.a.i.getValue()).booleanValue() || (((Boolean) com.oplus.systemui.plugins.common.config.a.h.getValue()).booleanValue() && !getContext().getResources().getBoolean(R.bool.config_qs_large_screen))) ? 4 : 2;
        Pair pair = new Pair(Float.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0)), Float.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0)));
        this.h = pair;
        this.r = typedArrayObtainStyledAttributes.getFloat(7, 1.0f);
        this.i = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        long j = typedArrayObtainStyledAttributes.getInt(8, 300);
        this.k = j;
        this.m = typedArrayObtainStyledAttributes.getColor(9, 0);
        this.n = typedArrayObtainStyledAttributes.getFloat(10, 0.0f);
        this.o = typedArrayObtainStyledAttributes.getFloat(11, 0.0f);
        this.p = typedArrayObtainStyledAttributes.getFloat(12, 0.0f);
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.g = ((Number) pair.c()).floatValue();
        n nVar = new n(this);
        this.b = nVar;
        setAdapter(nVar);
        setLayoutManager(new LinearLayoutManager(context));
        setOverScrollMode(2);
        setNestedScrollingEnabled(false);
        setClipToPadding(true);
        setClipChildren(true);
        this.l = new i(this, context, j);
        this.t = new a();
        setItemAnimator(null);
    }

    public static final void d(LyricsRecyclerView lyricsRecyclerView, AppCompatTextView appCompatTextView) {
        lyricsRecyclerView.getClass();
        int width = appCompatTextView.getWidth();
        int height = appCompatTextView.getHeight();
        int i = lyricsRecyclerView.f;
        if (i != 3) {
            if (i == 4) {
                int paddingLeft = (width - appCompatTextView.getPaddingLeft()) - appCompatTextView.getPaddingRight();
                if (paddingLeft < 0) {
                    paddingLeft = 0;
                }
                appCompatTextView.setPivotX((paddingLeft / 2.0f) + appCompatTextView.getPaddingLeft());
                Layout layout = appCompatTextView.getLayout();
                if (layout == null || layout.getLineCount() <= 0) {
                    int paddingTop = (height - appCompatTextView.getPaddingTop()) - appCompatTextView.getPaddingBottom();
                    appCompatTextView.setPivotY(((paddingTop >= 0 ? paddingTop : 0) / 2.0f) + appCompatTextView.getPaddingTop());
                    return;
                } else {
                    int lineTop = layout.getLineTop(0);
                    appCompatTextView.setPivotY(((layout.getLineBottom(layout.getLineCount() - 1) - lineTop) / 2.0f) + appCompatTextView.getPaddingTop() + lineTop);
                    return;
                }
            }
            if (i != 6) {
                appCompatTextView.setPivotX(0.0f);
                appCompatTextView.setPivotY(0.0f);
                return;
            }
        }
        appCompatTextView.setPivotX(width);
        appCompatTextView.setPivotY(0.0f);
    }

    public static final void f(int i, LyricsRecyclerView lyricsRecyclerView, Ref.IntRef intRef, Runnable runnable) {
        if (i != lyricsRecyclerView.v) {
            return;
        }
        int i2 = intRef.element - 1;
        intRef.element = i2;
        if (i2 == 0) {
            runnable.run();
        }
    }

    private final List<m> getVisibleLyricHolders() {
        ListBuilder listBuilder = new ListBuilder(10);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.ViewHolder childViewHolder = getChildViewHolder(getChildAt(i));
            m mVar = childViewHolder instanceof m ? (m) childViewHolder : null;
            if (mVar != null) {
                listBuilder.add(mVar);
            }
        }
        return AbstractC0324kl.h(listBuilder);
    }

    public final void e(float f, int i, Runnable runnable) {
        LyricsRecyclerView lyricsRecyclerView;
        int i2;
        Runnable runnable2;
        List<m> visibleLyricHolders = getVisibleLyricHolders();
        if (visibleLyricHolders.isEmpty()) {
            runnable.run();
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = visibleLyricHolders.size();
        for (m mVar : visibleLyricHolders) {
            mVar.itemView.animate().cancel();
            if (mVar.itemView.getAlpha() == f) {
                f(i, this, intRef, runnable);
                lyricsRecyclerView = this;
                i2 = i;
                runnable2 = runnable;
            } else {
                lyricsRecyclerView = this;
                i2 = i;
                runnable2 = runnable;
                mVar.itemView.animate().alpha(f).setDuration(200L).setInterpolator(com.oplus.systemui.plugins.shared.template.animator.interpolator.a.a).setListener(new o(mVar, i2, lyricsRecyclerView, intRef, runnable2)).start();
            }
            i = i2;
            this = lyricsRecyclerView;
            runnable = runnable2;
        }
    }

    public final void g(m mVar, int i) {
        boolean z = i == this.c;
        mVar.a.setTextColor(z ? this.d : this.e);
        float f = z ? 1.0f : this.r;
        AppCompatTextView appCompatTextView = mVar.a;
        h(appCompatTextView, z);
        if (appCompatTextView.getScaleX() == f && appCompatTextView.getScaleY() == f) {
            return;
        }
        appCompatTextView.setScaleX(f);
        appCompatTextView.setScaleY(f);
        appCompatTextView.requestLayout();
    }

    public final void h(AppCompatTextView appCompatTextView, boolean z) {
        if (appCompatTextView == null) {
            return;
        }
        Object tag = appCompatTextView.getTag(R.id.lyric_render_effect_tag);
        if ((tag instanceof Integer) && z == ((Number) tag).intValue()) {
            return;
        }
        appCompatTextView.setTag(R.id.lyric_render_effect_tag, Integer.valueOf(z ? 1 : 0));
        if (!z) {
            appCompatTextView.setRenderEffect((RenderEffect) B.getValue());
            appCompatTextView.setTypeface(D);
            appCompatTextView.getPaint().setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            appCompatTextView.setRenderEffect((RenderEffect) A.getValue());
            appCompatTextView.setTypeface(C);
            appCompatTextView.getPaint().setShadowLayer(this.p, this.n, this.o, this.m);
        }
    }

    public final void i(int i) {
        com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", AbstractC0517rj.h(i, "fadeInAfterLyricsSwitch switchGen="), null, 8);
        this.w = LyricsSwitchPhase.d;
        e(1.0f, i, new c(this, i, 3));
    }

    public final void j(int i) {
        com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", AbstractC0517rj.g(i, this.v, "onLyricsSwitchFinished switchGen=", " lyricsSwitchGeneration="), null, 8);
        if (i != this.v) {
            return;
        }
        this.w = LyricsSwitchPhase.b;
        l();
        com.oplus.systemui.plugins.shared.template.section.model.media.h hVar = this.x;
        if (hVar == null) {
            return;
        }
        this.x = null;
        o(hVar, true);
    }

    public final void k() {
        h hVar = this.z;
        int[] iArr = {hVar.a, hVar.b};
        int[] iArrCopyOf = Arrays.copyOf(iArr, 2);
        ArrayList arrayList = new ArrayList();
        for (int i : iArrCopyOf) {
            if (i >= 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Iterator it = L6.r0(new LinkedHashSet(arrayList)).iterator();
        while (it.hasNext()) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(((Number) it.next()).intValue());
            m mVar = viewHolderFindViewHolderForAdapterPosition instanceof m ? (m) viewHolderFindViewHolderForAdapterPosition : null;
            if (mVar != null) {
                AnimatorSet animatorSet = mVar.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                mVar.b = null;
            }
        }
        hVar.a = -1;
        hVar.b = -1;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null && linearLayoutManager.isSmoothScrolling()) {
            stopScroll();
        }
        int[] iArrCopyOf2 = Arrays.copyOf(iArr, 2);
        ArrayList arrayList2 = new ArrayList();
        for (int i2 : iArrCopyOf2) {
            if (i2 >= 0) {
                arrayList2.add(Integer.valueOf(i2));
            }
        }
        Intrinsics.checkNotNullParameter(arrayList2, "<this>");
        Intrinsics.checkNotNullParameter(arrayList2, "<this>");
        Iterator it2 = L6.r0(new LinkedHashSet(arrayList2)).iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(iIntValue);
            m mVar2 = viewHolderFindViewHolderForAdapterPosition2 instanceof m ? (m) viewHolderFindViewHolderForAdapterPosition2 : null;
            if (mVar2 != null) {
                g(mVar2, iIntValue);
            }
        }
    }

    public final void l() {
        for (m mVar : getVisibleLyricHolders()) {
            mVar.itemView.animate().cancel();
            mVar.itemView.setAlpha(1.0f);
        }
    }

    public final void m(Runnable runnable) {
        if (isComputingLayout() || getScrollState() != 0) {
            post(new com.oplus.systemui.livealert.classic.source.d(24, this, runnable));
        } else {
            runnable.run();
        }
    }

    public final void n(int i) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, this.q);
        }
    }

    public final void o(com.oplus.systemui.plugins.shared.template.section.model.media.h lyricModel, boolean z) {
        final int i;
        final int i2;
        Intrinsics.checkNotNullParameter(lyricModel, "lyricModel");
        if (!isAttachedToWindow()) {
            this.x = lyricModel;
            return;
        }
        List list = lyricModel.a;
        if (list == null) {
            list = EmptyList.b;
        }
        n nVar = this.b;
        List currentList = nVar.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        if (Intrinsics.areEqual(list, currentList)) {
            if (this.w != LyricsSwitchPhase.b) {
                return;
            }
            List currentList2 = nVar.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList2, "getCurrentList(...)");
            if (!currentList2.isEmpty() && (i2 = lyricModel.b) != (i = this.c) && i2 >= 0) {
                this.c = i2;
                if (z && !this.s && getVisibility() == 0) {
                    this.u++;
                    k();
                    final int i3 = this.u;
                    h hVar = this.z;
                    hVar.a = i;
                    hVar.b = i2;
                    StringBuilder sbN = com.heytap.log.a.n("startSmoothScroll old=", i, i2, " new=", " gen=");
                    sbN.append(i3);
                    sbN.append(" duration=");
                    sbN.append(this.k);
                    com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", sbN.toString(), null, 8);
                    i iVar = this.l;
                    iVar.setTargetPosition(i2);
                    RecyclerView.LayoutManager layoutManager = getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.startSmoothScroll(iVar);
                    }
                    final k kVar = new k(i3);
                    m(new Runnable() { // from class: com.oplus.systemui.plugins.shared.template.component.media.view.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            LyricsRecyclerView lyricsRecyclerView = this;
                            int i4 = lyricsRecyclerView.u;
                            int i5 = i3;
                            if (i5 != i4) {
                                com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", AbstractC0517rj.g(i5, i4, "notifyLyricTransition return gen=", " currentGen="), null, 8);
                                return;
                            }
                            int i6 = lyricsRecyclerView.c;
                            int i7 = i2;
                            if (i7 != i6) {
                                com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", AbstractC0517rj.g(i7, i6, "notifyLyricTransition return pos=", " current="), null, 8);
                                return;
                            }
                            k kVar2 = kVar;
                            n nVar2 = lyricsRecyclerView.b;
                            int i8 = i;
                            if (i8 >= 0 && i8 < nVar2.getItemCount()) {
                                nVar2.notifyItemChanged(i8, kVar2);
                            }
                            if (i7 < nVar2.getItemCount()) {
                                nVar2.notifyItemChanged(i7, kVar2);
                            }
                        }
                    });
                } else {
                    k();
                    n(i2);
                    if (i >= 0) {
                        m(new c(i, this, 4));
                    }
                    if (i2 >= 0) {
                        m(new c(i2, this, 4));
                    }
                }
            }
            this.x = null;
            return;
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", "updateCurrentLyric lyricModel:" + lyricModel + " lyricsSwitchPhase=" + this.w, null, 8);
        if (this.w != LyricsSwitchPhase.b) {
            this.x = lyricModel;
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        if (linearLayoutManager != null && linearLayoutManager.isSmoothScrolling()) {
            stopScroll();
        }
        int i4 = lyricModel.b;
        if (!z || this.s || getVisibility() != 0) {
            m(new f(this, list, i4, (Function0) null));
            return;
        }
        List currentList3 = nVar.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList3, "getCurrentList(...)");
        if (list.isEmpty()) {
            if (currentList3.isEmpty()) {
                return;
            }
            com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", "fadeOutAndClearLyrics", null, 8);
            int i5 = this.v + 1;
            this.v = i5;
            this.w = LyricsSwitchPhase.c;
            e(0.0f, i5, new c(i5, this, 0));
            return;
        }
        int i6 = this.v + 1;
        this.v = i6;
        if (currentList3.isEmpty()) {
            this.w = LyricsSwitchPhase.d;
            m(new f(this, list, i4, new e(this, i6, 1)));
        } else {
            this.w = LyricsSwitchPhase.c;
            e(0.0f, i6, new Kp(i6, this, list, i4));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        addOnChildAttachStateChangeListener(this.y);
        com.oplus.systemui.plugins.shared.template.section.model.media.h hVar = this.x;
        if (hVar == null) {
            return;
        }
        this.x = null;
        o(hVar, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        LyricsSwitchPhase lyricsSwitchPhase = this.w;
        LyricsSwitchPhase lyricsSwitchPhase2 = LyricsSwitchPhase.b;
        if (lyricsSwitchPhase != lyricsSwitchPhase2) {
            this.v++;
            this.w = lyricsSwitchPhase2;
            l();
        }
        removeOnChildAttachStateChangeListener(this.y);
        super.onDetachedFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return false;
    }

    public final void setAodModeStyle(boolean z) {
        if (this.s != z) {
            this.s = z;
            if (z) {
                a aVar = this.t;
                if (!aVar.a) {
                    aVar.a = true;
                    aVar.endAnimations();
                }
                setItemAnimator(aVar);
            } else {
                setItemAnimator(null);
            }
            LyricsSwitchPhase lyricsSwitchPhase = this.w;
            LyricsSwitchPhase lyricsSwitchPhase2 = LyricsSwitchPhase.b;
            if (lyricsSwitchPhase != lyricsSwitchPhase2) {
                this.v++;
                this.w = lyricsSwitchPhase2;
                l();
            }
            k();
            m(new com.oplus.systemui.livealert.classic.origin.h(this, z, 8));
        }
    }

    public final void setUseLargeTextSize(boolean z) {
        Pair pair = this.h;
        this.g = ((Number) (!z ? pair.c() : pair.d())).floatValue();
    }
}
