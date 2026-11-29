package com.oplus.systemui.plugins.shared.template.page.entity;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0435ok;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.seedling.animatorscenes.M;
import com.oplus.systemui.plugins.shared.template.component.model.C0846b;
import com.oplus.systemui.plugins.shared.template.component.model.C0853i;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0855k;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ f c;

    public /* synthetic */ d(f fVar, int i) {
        this.b = i;
        this.c = fVar;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        CustomLottieView customLottieView;
        switch (this.b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                f fVar = this.c;
                ViewGroup viewGroup = fVar.o;
                if (viewGroup != null && viewGroup.getChildCount() != 0 && (customLottieView = fVar.p) != null) {
                    customLottieView.setImageBitmap(bitmap);
                }
                return Unit.a;
            case 1:
                final f fVar2 = this.c;
                final int width = fVar2.k.getWidth();
                ViewGroup viewGroup2 = fVar2.k;
                final boolean z = viewGroup2.isAttachedToWindow() && viewGroup2.isShown();
                if (!z) {
                    return Unit.a;
                }
                Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.oplus.systemui.plugins.shared.template.page.entity.e
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j) {
                        Bundle bundle;
                        f fVar3 = fVar2;
                        LinkedHashMap linkedHashMap = fVar3.r;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = linkedHashMap.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            w wVar = (w) ((Map.Entry) it.next()).getValue();
                            Animator animatorE = wVar instanceof com.oplus.systemui.plugins.shared.template.animator.page.e ? ((com.oplus.systemui.plugins.shared.template.animator.page.e) wVar).e() : null;
                            if (animatorE != null) {
                                arrayList.add(animatorE);
                            }
                        }
                        LinkedHashMap linkedHashMap2 = fVar3.r;
                        for (w wVar2 : linkedHashMap2.values()) {
                            if (wVar2 instanceof com.oplus.systemui.plugins.shared.template.animator.page.e) {
                                ((com.oplus.systemui.plugins.shared.template.animator.page.e) wVar2).d();
                            }
                        }
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(fVar3.q, Integer.MIN_VALUE);
                        ViewGroup viewGroup3 = fVar3.k;
                        int i = 0;
                        viewGroup3.measure(iMakeMeasureSpec, 0);
                        for (w wVar3 : linkedHashMap2.values()) {
                            if (wVar3 instanceof com.oplus.systemui.plugins.shared.template.animator.page.e) {
                                ((com.oplus.systemui.plugins.shared.template.animator.page.e) wVar3).i();
                            }
                        }
                        int measuredWidth = viewGroup3.getMeasuredWidth();
                        StringBuilder sb = new StringBuilder("page-frame ");
                        int i2 = width;
                        com.heytap.log.a.x(sb, i2, " -> ", measuredWidth, ", ");
                        sb.append(z);
                        com.oplus.systemui.plugins.common.util.o.t("Template", "CapsulePage", sb.toString());
                        if (i2 <= 0 || Math.abs(measuredWidth - i2) <= 20) {
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                ((Animator) obj2).start();
                            }
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = arrayList.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj3 = arrayList.get(i3);
                            i3++;
                            long duration = ((Animator) obj3).getDuration();
                            Long lValueOf = Long.valueOf(duration);
                            if (duration <= 0) {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                arrayList2.add(lValueOf);
                            }
                        }
                        Long l = (Long) L6.j0(arrayList2);
                        long jLongValue = l != null ? l.longValue() : 200L;
                        AnimatorSet animatorSet = new AnimatorSet();
                        Context context = fVar3.h;
                        boolean zU = com.oplus.systemui.plugins.common.util.o.u(context);
                        ViewGroup viewGroup4 = fVar3.s;
                        ViewGroup viewGroup5 = fVar3.t;
                        if (!zU) {
                            viewGroup5 = viewGroup4;
                        }
                        ViewGroup viewGroup6 = com.oplus.systemui.plugins.common.util.o.u(context) ? viewGroup4 : viewGroup5;
                        List<com.oplus.systemui.plugins.shared.template.animator.page.a> listB = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.template.animator.page.a(jLongValue, i2, measuredWidth));
                        com.heytap.log.log.h hVar = new com.heytap.log.log.h(fVar3.k, viewGroup5, viewGroup6, listB, new C0435ok(i2, measuredWidth, fVar3, arrayList, animatorSet));
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        ArrayList arrayList3 = new ArrayList(I6.W(listB));
                        for (com.oplus.systemui.plugins.shared.template.animator.page.a aVar : listB) {
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(aVar.a, aVar.b);
                            valueAnimatorOfInt.setDuration(aVar.c);
                            valueAnimatorOfInt.setInterpolator(com.oplus.systemui.plugins.shared.template.animator.interpolator.a.a);
                            valueAnimatorOfInt.addUpdateListener(new C0709yf(10, hVar));
                            arrayList3.add(valueAnimatorOfInt);
                        }
                        animatorSet2.playSequentially(arrayList3);
                        animatorSet2.addListener(new com.oplus.systemui.plugins.shared.template.animator.page.c());
                        animatorSet2.addListener(new com.oplus.systemui.plugins.shared.template.animator.page.b(hVar, 1));
                        animatorSet2.addListener(new com.oplus.systemui.plugins.shared.template.animator.page.b(hVar, 0));
                        try {
                            JSONArray jSONArray = new JSONArray();
                            for (com.oplus.systemui.plugins.shared.template.animator.page.a aVar2 : listB) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("startValue", aVar2.a);
                                jSONObject.put("endValue", aVar2.b);
                                jSONObject.put(StatisticsTrackUtil.KEY_DURATION, aVar2.c);
                                jSONObject.put("interpolator", 0);
                                jSONArray.put(jSONObject);
                            }
                            String string = jSONArray.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            bundle = new Bundle();
                            bundle.putBoolean("needBlurEffect", false);
                            bundle.putString("animValue", string);
                            bundle.putInt(UTraceSQLiteHelperKt.COL_TYPE, 0);
                            bundle.putInt("animObjTag", R.id.tag_animation);
                        } catch (JSONException unused) {
                            bundle = new Bundle();
                        }
                        C0435ok c0435ok = (C0435ok) hVar.f;
                        c0435ok.a(animatorSet2, bundle);
                        animatorSet2.addListener(new M(hVar, animatorSet2, bundle, 7));
                        c0435ok.onStatusChanged("SizeChangeAnimationStart", bundle);
                    }
                });
                return Unit.a;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                com.oplus.systemui.plugins.common.util.o.d("Template", "CapsulePage", AbstractC0517rj.h(iIntValue, "collect spaceWidth: "), null, 8);
                f fVar3 = this.c;
                ViewGroup.LayoutParams layoutParams = fVar3.m.getLayoutParams();
                if (layoutParams == null || layoutParams.width != iIntValue) {
                    if (layoutParams != null) {
                        layoutParams.width = iIntValue;
                    }
                    fVar3.m.setLayoutParams(layoutParams);
                }
                return Unit.a;
            case 3:
                int iIntValue2 = ((Number) obj).intValue();
                com.oplus.systemui.plugins.common.util.o.d("Template", "CapsulePage", AbstractC0517rj.h(iIntValue2, "collect capsuleHeight: "), null, 8);
                f fVar4 = this.c;
                ViewGroup.LayoutParams layoutParams2 = fVar4.k.getLayoutParams();
                if (layoutParams2 == null || layoutParams2.height != iIntValue2) {
                    if (layoutParams2 != null) {
                        layoutParams2.height = iIntValue2;
                    }
                    fVar4.k.setLayoutParams(layoutParams2);
                }
                return Unit.a;
            case 4:
                String str = (String) obj;
                f fVar5 = this.c;
                fVar5.k.setContentDescription(str);
                ViewGroup viewGroup3 = fVar5.o;
                if (viewGroup3 != null) {
                    viewGroup3.setContentDescription(str);
                }
                return Unit.a;
            default:
                InterfaceC0856l interfaceC0856l = (InterfaceC0856l) obj;
                f fVar6 = this.c;
                fVar6.k.setBackground(null);
                boolean z2 = interfaceC0856l instanceof C0854j;
                ViewGroup viewGroup4 = fVar6.k;
                if (z2) {
                    viewGroup4.setBackgroundColor(((C0854j) interfaceC0856l).a);
                } else if (interfaceC0856l instanceof C0855k) {
                    viewGroup4.setBackground(((C0855k) interfaceC0856l).a);
                } else {
                    if (!(interfaceC0856l instanceof C0853i)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC0852h interfaceC0852h = ((C0853i) interfaceC0856l).a;
                    if (interfaceC0852h instanceof C0846b) {
                        viewGroup4.setBackground(((C0846b) interfaceC0852h).a);
                    }
                }
                return Unit.a;
        }
    }
}
