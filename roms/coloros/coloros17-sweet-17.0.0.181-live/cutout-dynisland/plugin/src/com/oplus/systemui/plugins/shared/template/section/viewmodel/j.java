package com.oplus.systemui.plugins.shared.template.section.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Ra {
    public final /* synthetic */ Ra b;

    public j(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.ArrayList] */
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
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        SectionViewModelImpl$special$$inlined$map$5$2$1 sectionViewModelImpl$special$$inlined$map$5$2$1;
        Object arrayList;
        Map mapB;
        if (continuation instanceof SectionViewModelImpl$special$$inlined$map$5$2$1) {
            sectionViewModelImpl$special$$inlined$map$5$2$1 = (SectionViewModelImpl$special$$inlined$map$5$2$1) continuation;
            int i = sectionViewModelImpl$special$$inlined$map$5$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sectionViewModelImpl$special$$inlined$map$5$2$1.label = i - Integer.MIN_VALUE;
            } else {
                sectionViewModelImpl$special$$inlined$map$5$2$1 = new SectionViewModelImpl$special$$inlined$map$5$2$1(this, continuation);
            }
        } else {
            sectionViewModelImpl$special$$inlined$map$5$2$1 = new SectionViewModelImpl$special$$inlined$map$5$2$1(this, continuation);
        }
        Object obj2 = sectionViewModelImpl$special$$inlined$map$5$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sectionViewModelImpl$special$$inlined$map$5$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.model.f fVar = (com.oplus.systemui.plugins.shared.data.model.f) obj;
            if (fVar == null || (mapB = fVar.b()) == null) {
                arrayList = EmptyList.b;
            } else {
                arrayList = new ArrayList();
                for (Map.Entry entry : mapB.entrySet()) {
                    String str = entry.getValue() != null ? (String) entry.getKey() : null;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            }
            sectionViewModelImpl$special$$inlined$map$5$2$1.label = 1;
            if (this.b.a(arrayList, sectionViewModelImpl$special$$inlined$map$5$2$1) == coroutine_suspended) {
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
