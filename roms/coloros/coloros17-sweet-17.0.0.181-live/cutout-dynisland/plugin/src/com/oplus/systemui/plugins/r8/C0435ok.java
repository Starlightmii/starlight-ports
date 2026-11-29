package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.ViewGroup;
import com.coe.expr.internal.TokenType;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0435ok implements com.oplus.systemui.plugins.shared.template.animator.page.d {
    public int b;
    public int c;
    public Object d;
    public Object e;
    public final Object f;

    public C0435ok(String source, MathContext mathContext) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mathContext, "mathContext");
        this.d = source;
        this.e = mathContext;
        this.f = new ArrayList();
    }

    public static boolean d(char c) {
        if (c != '.') {
            return '0' <= c && c < ':';
        }
        return true;
    }

    public static boolean e(char c, char c2, char c3) {
        if (d(c) || c == '.') {
            return true;
        }
        if (c == 'e' || c == 'E') {
            if (d(c2)) {
                return d(c3) || c3 == '+' || c3 == '-';
            }
            return false;
        }
        if (c == '+' || c == '-') {
            return (c2 == 'e' || c2 == 'E') && d(c3);
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.d
    public void A(Animator animator, Bundle params) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = new StringBuilder("onChangedEnd: ");
        int i = this.b;
        sb.append(i);
        sb.append(" -> ");
        int i2 = this.c;
        sb.append(i2);
        com.oplus.systemui.plugins.common.util.o.t("Template", "CapsulePage", sb.toString());
        com.oplus.systemui.plugins.shared.template.page.entity.f fVar = (com.oplus.systemui.plugins.shared.template.page.entity.f) this.d;
        fVar.j.j.g(Boolean.FALSE);
        if (i > i2) {
            ViewGroup viewGroup = fVar.k;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = -1;
            viewGroup.setLayoutParams(layoutParams);
        }
        com.oplus.systemui.plugins.shared.template.animator.page.d dVar = fVar.d;
        if (dVar != null) {
            dVar.A((AnimatorSet) this.e, params);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.oplus.systemui.plugins.shared.template.animator.page.d
    public void a(Animator animator, Bundle params) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(params, "params");
        com.oplus.systemui.plugins.shared.template.page.entity.f fVar = (com.oplus.systemui.plugins.shared.template.page.entity.f) this.d;
        com.oplus.systemui.plugins.shared.template.animator.page.d dVar = fVar.d;
        ArrayList arrayList = (ArrayList) this.f;
        int size = arrayList.size();
        StringBuilder sb = new StringBuilder("onPreChanged: ");
        int i = this.b;
        sb.append(i);
        sb.append(" -> ");
        int i2 = this.c;
        sb.append(i2);
        sb.append(", ");
        sb.append(dVar);
        sb.append(", ");
        sb.append(size);
        com.oplus.systemui.plugins.common.util.o.t("Template", "CapsulePage", sb.toString());
        fVar.j.j.g(Boolean.TRUE);
        if (i > i2) {
            ViewGroup viewGroup = fVar.k;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = i;
            viewGroup.setLayoutParams(layoutParams);
        }
        boolean zIsEmpty = arrayList.isEmpty();
        AnimatorSet animatorSet = (AnimatorSet) this.e;
        if (zIsEmpty) {
            animatorSet.playTogether(animator);
        } else {
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.addAll(arrayList);
            arrayList2.add(animator);
            animatorSet.playTogether(arrayList2);
        }
        com.oplus.systemui.plugins.shared.template.animator.page.d dVar2 = fVar.d;
        if (dVar2 != null) {
            dVar2.a(animatorSet, params);
        }
    }

    public void b(TokenType tokenType, BigDecimal bigDecimal) {
        String strSubstring = ((String) this.d).substring(this.b, this.c);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        ((ArrayList) this.f).add(new Jn(tokenType, strSubstring, bigDecimal));
    }

    public char c() {
        int i = this.c;
        this.c = i + 1;
        return ((String) this.d).charAt(i);
    }

    public boolean f(char c) {
        int i = this.c;
        String str = (String) this.d;
        if ((i >= str.length()) || str.charAt(this.c) != c) {
            return false;
        }
        this.c++;
        return true;
    }

    public char g() {
        int i = this.c;
        String str = (String) this.d;
        if (i >= str.length()) {
            return (char) 0;
        }
        return str.charAt(this.c);
    }

    @Override // com.oplus.systemui.plugins.shared.api.b
    public void onStatusChanged(String str, Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        com.oplus.systemui.plugins.shared.template.animator.page.d dVar = ((com.oplus.systemui.plugins.shared.template.page.entity.f) this.d).d;
        if (dVar != null) {
            dVar.onStatusChanged(str, params);
        }
    }

    public C0435ok() {
        this.f = new defpackage.c();
        this.d = null;
        this.e = null;
        this.b = 0;
        this.c = 0;
    }

    public C0435ok(int i, int i2, com.oplus.systemui.plugins.shared.template.page.entity.f fVar, ArrayList arrayList, AnimatorSet animatorSet) {
        this.b = i;
        this.c = i2;
        this.d = fVar;
        this.f = arrayList;
        this.e = animatorSet;
    }
}
