package com.oplus.vfxsdk.rsview;

import android.graphics.RuntimeShader;
import com.oplus.systemui.plugins.r8.AbstractC0129dk;
import com.oplus.systemui.plugins.r8.C0142e6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.vfxsdk.common.AnimatorType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC0129dk {
    public final RuntimeShader o;
    public final a p;
    public final InterfaceC0206ge q;

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public a(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r36v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    @Override // com.oplus.vfxsdk.common.a
    public final C0142e6 b(String uniformName) {
        Intrinsics.checkNotNullParameter(uniformName, "uniformName");
        return (C0142e6) ((HashMap) this.q.getValue()).get(uniformName);
    }

    @Override // com.oplus.vfxsdk.common.a
    public final void f(String stateKey, boolean z, Function0 function0) {
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        super.f(stateKey, z, function0);
        if (this.d == AnimatorType.b) {
            HashMap map = (HashMap) this.q.getValue();
            Intrinsics.checkNotNullParameter(map, "<this>");
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                C0142e6 c0142e6 = (C0142e6) entry.getValue();
                c0142e6.getClass();
                C0142e6 c0142e7 = new C0142e6();
                c0142e7.a = c0142e6.a;
                c0142e7.b = c0142e6.b;
                c0142e7.d = c0142e6.d;
                c0142e7.c = C0142e6.b(c0142e6.c);
                Intrinsics.checkNotNull(c0142e7, "null cannot be cast to non-null type V of com.oplus.vfxsdk.rsview.AnimatorEffectShader.deepCopy$lambda$2$lambda$1");
                map2.put(key, c0142e7);
            }
        }
        AnimatorType animatorType = AnimatorType.c;
        Intrinsics.checkNotNullParameter(animatorType, "<set-?>");
        this.d = animatorType;
    }

    @Override // com.oplus.vfxsdk.common.d
    public final com.oplus.vfxsdk.common.a getAnimator() {
        return this.p;
    }
}
