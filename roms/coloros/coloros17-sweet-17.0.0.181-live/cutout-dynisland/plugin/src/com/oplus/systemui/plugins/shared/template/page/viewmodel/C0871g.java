package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.data.model.LACapsuleSectionStyle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.viewmodel.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0871g implements Ra {
    public final /* synthetic */ Ra b;

    public C0871g(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        CapsulePageViewModel$special$$inlined$map$1$2$1 capsulePageViewModel$special$$inlined$map$1$2$1;
        if (continuation instanceof CapsulePageViewModel$special$$inlined$map$1$2$1) {
            capsulePageViewModel$special$$inlined$map$1$2$1 = (CapsulePageViewModel$special$$inlined$map$1$2$1) continuation;
            int i = capsulePageViewModel$special$$inlined$map$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                capsulePageViewModel$special$$inlined$map$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                capsulePageViewModel$special$$inlined$map$1$2$1 = new CapsulePageViewModel$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            capsulePageViewModel$special$$inlined$map$1$2$1 = new CapsulePageViewModel$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = capsulePageViewModel$special$$inlined$map$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = capsulePageViewModel$special$$inlined$map$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            Map map = ((com.oplus.systemui.plugins.shared.data.model.b) obj).f;
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.a.H(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                String str = (String) entry.getKey();
                com.oplus.systemui.plugins.shared.data.model.f fVar = (com.oplus.systemui.plugins.shared.data.model.f) entry.getValue();
                com.oplus.systemui.plugins.common.util.o.d("Template", "CapsulePageViewModel", "sectionsTemplateData: " + str + ", style:" + fVar.a(), null, 8);
                Object objA = fVar.a();
                LACapsuleSectionStyle lACapsuleSectionStyle = objA instanceof LACapsuleSectionStyle ? (LACapsuleSectionStyle) objA : null;
                if (lACapsuleSectionStyle == null) {
                    lACapsuleSectionStyle = LACapsuleSectionStyle.b;
                }
                linkedHashMap.put(key, lACapsuleSectionStyle);
            }
            capsulePageViewModel$special$$inlined$map$1$2$1.label = 1;
            if (this.b.a(linkedHashMap, capsulePageViewModel$special$$inlined$map$1$2$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}
