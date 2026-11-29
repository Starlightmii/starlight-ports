package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n extends ListAdapter {
    public final /* synthetic */ LyricsRecyclerView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(LyricsRecyclerView lyricsRecyclerView) {
        super(new j());
        this.a = lyricsRecyclerView;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.animation.AnimatorSet, com.oplus.systemui.plugins.common.util.d] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(m holder, int i, List payloads) {
        String str;
        ValueAnimator valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfObject;
        byte b;
        final int i2 = 0;
        final int i3 = 1;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        ?? r8 = 0;
        RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null;
        byte b2 = -1;
        if (layoutParams2 == null) {
            layoutParams2 = new RecyclerView.LayoutParams(-1, -2);
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = i < getItemCount() - 1 ? this.a.j : 0;
        holder.itemView.setLayoutParams(layoutParams2);
        String str2 = "getItem(...)";
        if (payloads.isEmpty()) {
            Object item = getItem(i);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            holder.a((com.oplus.systemui.plugins.shared.data.media.model.r) item, i);
            return;
        }
        String str3 = ((com.oplus.systemui.plugins.shared.data.media.model.r) getItem(i)).b;
        final AppCompatTextView appCompatTextView = holder.a;
        appCompatTextView.setText(str3);
        boolean z = false;
        for (Object obj : payloads) {
            if (obj instanceof k) {
                int i4 = ((k) obj).a;
                LyricsRecyclerView lyricsRecyclerView = holder.c;
                int i5 = lyricsRecyclerView.u;
                if (i4 != i5) {
                    StringBuilder sbN = com.heytap.log.a.n("startTransitionAnimation return pos=", i, i4, " gen=", " currentGen=");
                    sbN.append(i5);
                    com.oplus.systemui.plugins.common.util.o.d("Template", "LyricsRecyclerView", sbN.toString(), r8, 8);
                    lyricsRecyclerView.g(holder, i);
                    b = b2;
                    str = str2;
                } else {
                    AnimatorSet animatorSet = holder.b;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    holder.b = r8;
                    boolean z2 = i == lyricsRecyclerView.c;
                    float f = z2 ? 1.0f : lyricsRecyclerView.r;
                    int i6 = z2 ? lyricsRecyclerView.d : lyricsRecyclerView.e;
                    LyricsRecyclerView.d(lyricsRecyclerView, appCompatTextView);
                    lyricsRecyclerView.h(appCompatTextView, z2);
                    ListBuilder listBuilder = new ListBuilder(10);
                    float scaleX = appCompatTextView.getScaleX();
                    str = str2;
                    long j = lyricsRecyclerView.k;
                    if (scaleX == f) {
                        valueAnimatorOfFloat = null;
                    } else {
                        valueAnimatorOfFloat = ValueAnimator.ofFloat(appCompatTextView.getScaleX(), f);
                        valueAnimatorOfFloat.setDuration(j);
                        valueAnimatorOfFloat.setInterpolator(com.oplus.systemui.plugins.shared.template.animator.interpolator.a.a);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.systemui.plugins.shared.template.component.media.view.g
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                AppCompatTextView appCompatTextView2 = appCompatTextView;
                                switch (i2) {
                                    case 0:
                                        InterfaceC0206ge interfaceC0206ge = LyricsRecyclerView.A;
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        Object animatedValue = animation.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        float fFloatValue = ((Float) animatedValue).floatValue();
                                        appCompatTextView2.setScaleX(fFloatValue);
                                        appCompatTextView2.setScaleY(fFloatValue);
                                        break;
                                    default:
                                        InterfaceC0206ge interfaceC0206ge2 = LyricsRecyclerView.A;
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        Object animatedValue2 = animation.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                                        appCompatTextView2.setTextColor(((Integer) animatedValue2).intValue());
                                        break;
                                }
                            }
                        });
                    }
                    if (valueAnimatorOfFloat != null) {
                        listBuilder.add(valueAnimatorOfFloat);
                    }
                    if (appCompatTextView.getCurrentTextColor() == i6) {
                        valueAnimatorOfObject = null;
                    } else {
                        valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(appCompatTextView.getCurrentTextColor()), Integer.valueOf(i6));
                        valueAnimatorOfObject.setDuration(j);
                        valueAnimatorOfObject.setInterpolator(com.oplus.systemui.plugins.shared.template.animator.interpolator.a.a);
                        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.systemui.plugins.shared.template.component.media.view.g
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                AppCompatTextView appCompatTextView2 = appCompatTextView;
                                switch (i3) {
                                    case 0:
                                        InterfaceC0206ge interfaceC0206ge = LyricsRecyclerView.A;
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        Object animatedValue = animation.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        float fFloatValue = ((Float) animatedValue).floatValue();
                                        appCompatTextView2.setScaleX(fFloatValue);
                                        appCompatTextView2.setScaleY(fFloatValue);
                                        break;
                                    default:
                                        InterfaceC0206ge interfaceC0206ge2 = LyricsRecyclerView.A;
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        Object animatedValue2 = animation.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                                        appCompatTextView2.setTextColor(((Integer) animatedValue2).intValue());
                                        break;
                                }
                            }
                        });
                    }
                    if (valueAnimatorOfObject != null) {
                        listBuilder.add(valueAnimatorOfObject);
                    }
                    ListBuilder listBuilderH = AbstractC0324kl.h(listBuilder);
                    if (listBuilderH.isEmpty()) {
                        lyricsRecyclerView.g(holder, i);
                        if (i4 != lyricsRecyclerView.u) {
                            b = -1;
                        } else {
                            h hVar = lyricsRecyclerView.z;
                            b = -1;
                            hVar.a = -1;
                            hVar.b = -1;
                        }
                    } else {
                        b = -1;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(listBuilderH);
                        animatorSet2.addListener(new l(i4, lyricsRecyclerView, i, holder));
                        holder.b = animatorSet2;
                        animatorSet2.start();
                    }
                }
                z = true;
                b2 = b;
                str2 = str;
                r8 = 0;
            }
        }
        String str4 = str2;
        if (z) {
            return;
        }
        Object item2 = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item2, str4);
        holder.a((com.oplus.systemui.plugins.shared.data.media.model.r) item2, i);
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        m holder = (m) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder(holder, i, new ArrayList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LyricsRecyclerView lyricsRecyclerView = this.a;
        View viewInflate = LayoutInflater.from(lyricsRecyclerView.getContext()).inflate(R.layout.normal_card_media_player_lyric_item, parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate;
        if (LyricsRecyclerView.C == null) {
            LyricsRecyclerView.C = appCompatTextView.getTypeface();
        }
        if (LyricsRecyclerView.D == null) {
            LyricsRecyclerView.D = Typeface.create(LyricsRecyclerView.C, lyricsRecyclerView.i, false);
        }
        appCompatTextView.setTextAlignment(lyricsRecyclerView.f);
        appCompatTextView.setTextSize(0, lyricsRecyclerView.g);
        appCompatTextView.setScaleX(1.0f);
        appCompatTextView.setScaleY(1.0f);
        return new m(lyricsRecyclerView, appCompatTextView);
    }
}
