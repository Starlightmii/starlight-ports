package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import com.oplus.systemui.plugins.r8.W5;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0805n {
    public static final W5 b = new W5(Float.TYPE, "blurRadius", 8);
    public final View a;

    public C0805n(View capsuleContentView) {
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        this.a = capsuleContentView;
    }

    public final ObjectAnimator a(PropertyValuesHolder propertyValuesHolder, C0793b c0793b) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.a, propertyValuesHolder);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(c0793b.a);
        objectAnimatorOfPropertyValuesHolder.setDuration(c0793b.b);
        objectAnimatorOfPropertyValuesHolder.setStartDelay(c0793b.c);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "apply(...)");
        return objectAnimatorOfPropertyValuesHolder;
    }

    public final AnimatorSet b(C0806o from, C0806o to, C0793b defaultProperties, Map propertiesMap) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(defaultProperties, "defaultProperties");
        Intrinsics.checkNotNullParameter(propertiesMap, "propertiesMap");
        ArrayList arrayList = new ArrayList();
        if (from.a != to.a) {
            C0793b c0793b = (C0793b) propertiesMap.get("alpha");
            if (c0793b == null) {
                c0793b = defaultProperties;
            }
            PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, from.a, to.a);
            Intrinsics.checkNotNull(propertyValuesHolderOfFloat);
            arrayList.add(a(propertyValuesHolderOfFloat, c0793b));
        }
        if (from.b != to.b) {
            C0793b c0793b2 = (C0793b) propertiesMap.get("scale");
            if (c0793b2 == null) {
                c0793b2 = defaultProperties;
            }
            PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, from.b, to.b);
            PropertyValuesHolder propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, from.b, to.b);
            Intrinsics.checkNotNull(propertyValuesHolderOfFloat2);
            Intrinsics.checkNotNull(propertyValuesHolderOfFloat3);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.a, propertyValuesHolderOfFloat2, propertyValuesHolderOfFloat3);
            objectAnimatorOfPropertyValuesHolder.setInterpolator(c0793b2.a);
            objectAnimatorOfPropertyValuesHolder.setDuration(c0793b2.b);
            objectAnimatorOfPropertyValuesHolder.setStartDelay(c0793b2.c);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "apply(...)");
            arrayList.add(objectAnimatorOfPropertyValuesHolder);
        }
        if (from.c != to.c) {
            C0793b c0793b3 = (C0793b) propertiesMap.get("translationX");
            if (c0793b3 == null) {
                c0793b3 = defaultProperties;
            }
            PropertyValuesHolder propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, from.c, to.c);
            Intrinsics.checkNotNull(propertyValuesHolderOfFloat4);
            arrayList.add(a(propertyValuesHolderOfFloat4, c0793b3));
        }
        if (from.d != to.d) {
            C0793b c0793b4 = (C0793b) propertiesMap.get("translationY");
            if (c0793b4 == null) {
                c0793b4 = defaultProperties;
            }
            PropertyValuesHolder propertyValuesHolderOfFloat5 = PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, from.d, to.d);
            Intrinsics.checkNotNull(propertyValuesHolderOfFloat5);
            arrayList.add(a(propertyValuesHolderOfFloat5, c0793b4));
        }
        if (com.oplus.systemui.plugins.common.util.a.a() && from.e != to.e) {
            C0793b c0793b5 = (C0793b) propertiesMap.get("blurRadius");
            if (c0793b5 != null) {
                defaultProperties = c0793b5;
            }
            PropertyValuesHolder propertyValuesHolderOfFloat6 = PropertyValuesHolder.ofFloat(b, from.e, to.e);
            Intrinsics.checkNotNull(propertyValuesHolderOfFloat6);
            arrayList.add(a(propertyValuesHolderOfFloat6, defaultProperties));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new C0804m(from, this, to, 1));
        return animatorSet;
    }

    public final ValueAnimator c(C0806o from, C0806o to, C0793b properties) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(properties, "properties");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(properties.a);
        valueAnimatorOfFloat.setDuration(properties.b);
        valueAnimatorOfFloat.setStartDelay(properties.c);
        valueAnimatorOfFloat.addListener(new C0804m(from, this, to, 0));
        valueAnimatorOfFloat.addUpdateListener(new C0803l(from, to, this, 0));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
