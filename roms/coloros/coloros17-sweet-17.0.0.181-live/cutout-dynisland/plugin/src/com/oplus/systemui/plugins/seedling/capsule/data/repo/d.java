package com.oplus.systemui.plugins.seedling.capsule.data.repo;

import android.animation.Animator;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.k;
import com.oplus.systemui.plugins.seedling.capsule.data.model.CapsuleSizeChangeAnimationSegment;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.B;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.m;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements k {
    public final /* synthetic */ View b;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.capsule.data.model.e c;
    public final /* synthetic */ h d;

    public d(View view, com.oplus.systemui.plugins.seedling.capsule.data.model.e eVar, h hVar) {
        this.b = view;
        this.c = eVar;
        this.d = hVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public final void d(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.getInt("width", 0);
        this.c.getClass();
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public final void m(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("color", this.d.b);
        CapsuleView capsuleView = (CapsuleView) this.c;
        capsuleView.getClass();
        int iArgb = Color.argb(64, Color.red(i), Color.green(i), Color.blue(i));
        o.t("Capsule", "CapsuleView", com.heytap.log.a.h("stroke color: ", Integer.toHexString(iArgb), ", ", Integer.toHexString(capsuleView.e)));
        if (iArgb != capsuleView.e) {
            capsuleView.e = iArgb;
            if (capsuleView.d <= 0.0f) {
                GradientDrawable gradientDrawable = capsuleView.f;
                if (gradientDrawable == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("foregroundDrawable");
                    gradientDrawable = null;
                }
                gradientDrawable.setStroke(capsuleView.getContext().getResources().getDimensionPixelSize(R.dimen.capsule_stroke_width), capsuleView.e);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public final void p(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public final void q(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.getInt("width", 0);
        ((CapsuleView) this.c).setCapsuleWidthChanged(false);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.k
    public final void x(Bundle bundle) {
        com.oplus.systemui.plugins.seedling.capsule.data.model.c data;
        Intrinsics.checkNotNullParameter(bundle, "params");
        View view = this.b;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        try {
            if (bundle.containsKey(UTraceSQLiteHelperKt.COL_TYPE) && bundle.containsKey("animValue")) {
                int i = bundle.getInt(UTraceSQLiteHelperKt.COL_TYPE);
                boolean z = com.oplus.systemui.plugins.common.util.a.a() && bundle.getBoolean("needBlurEffect", false);
                String string = bundle.getString("animValue");
                int i2 = bundle.getInt("animObjTag", 0);
                Object tag = view.getTag(i2);
                Animator animator = tag instanceof Animator ? (Animator) tag : null;
                if (animator == null) {
                    o.B("Capsule", "CapsuleSizeChangeAnimationData", "animatorTag=" + i2 + " view=" + view, 8);
                }
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    arrayList.add(new CapsuleSizeChangeAnimationSegment(jSONObject.getInt("startValue"), jSONObject.getInt("endValue"), jSONObject.optInt("interpolator", 0), jSONObject.getLong(StatisticsTrackUtil.KEY_DURATION)));
                }
                data = new com.oplus.systemui.plugins.seedling.capsule.data.model.c(i, z, animator, arrayList);
                if (animator != null) {
                    animator.addListener(new com.oplus.systemui.plugins.seedling.capsule.data.model.b(0, data));
                }
            } else {
                data = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (data == null) {
            o.B("Capsule", "CapsulesRepository", "onStatusChanged animData null, bundle = " + bundle, 8);
            return;
        }
        o.d("Capsule", "CapsulesRepository", "onStatusChanged SizeChangeAnimationStart: " + data, null, 8);
        CapsuleView capsuleView = (CapsuleView) this.c;
        capsuleView.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        capsuleView.setCapsuleWidthChanged(true);
        B b = capsuleView.b;
        if (b != null) {
            Intrinsics.checkNotNullParameter(data, "data");
            o.d("Capsule", "CapsuleViewModel", "onSizeChangeAnimationStart: " + data, null, 8);
            if (data.a != 0) {
                return;
            }
            com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_WIDTH_CHANGE", new A(b, data), new m(1, data)));
        }
    }
}
