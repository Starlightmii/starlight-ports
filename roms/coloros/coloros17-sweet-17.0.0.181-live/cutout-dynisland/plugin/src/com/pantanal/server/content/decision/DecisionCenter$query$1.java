package com.pantanal.server.content.decision;

import com.oplus.systemui.plugins.r8.C0451p8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Uo;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.DecisionCenter$query$1", f = "DecisionCenter.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
final class DecisionCenter$query$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $entranceType;
    final /* synthetic */ UTraceContext $uTraceContext;
    int label;

    /* JADX INFO: renamed from: com.pantanal.server.content.decision.DecisionCenter$query$1$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(c = "com.pantanal.server.content.decision.DecisionCenter$query$1$2", f = "DecisionCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $entranceType;
        final /* synthetic */ List<ServiceInfo> $newList;
        final /* synthetic */ UTraceContext $uTraceContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List list, UTraceContext uTraceContext, Integer num, Continuation continuation) {
            super(2, continuation);
            this.$newList = list;
            this.$uTraceContext = uTraceContext;
            this.$entranceType = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$newList, this.$uTraceContext, this.$entranceType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
            a.a(a.c, this.$newList, this.$uTraceContext, this.$entranceType);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecisionCenter$query$1(UTraceContext uTraceContext, Integer num, Continuation continuation) {
        super(2, continuation);
        this.$uTraceContext = uTraceContext;
        this.$entranceType = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DecisionCenter$query$1(this.$uTraceContext, this.$entranceType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((DecisionCenter$query$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashSet linkedHashSet;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            a.c.getClass();
            if (a.g().containsKey(Integer.MIN_VALUE)) {
                linkedHashSet = null;
            } else {
                linkedHashSet = new LinkedHashSet();
                if (!a.g().isEmpty()) {
                    Iterator it = a.g().keySet().iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(Integer.valueOf(((Number) it.next()).intValue()));
                    }
                }
                if (!a.f().isEmpty()) {
                    Iterator it2 = a.f().keySet().iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.add(Integer.valueOf(((Number) it2.next()).intValue()));
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    linkedHashSet = null;
                }
            }
            a.c.getClass();
            C0451p8 c0451p8C = a.c();
            UTraceContext uTraceContext = this.$uTraceContext;
            c0451p8C.getClass();
            ArrayList arrayListC = C0451p8.c(linkedHashSet, uTraceContext);
            JSONArray jSONArray = new JSONArray();
            int size = arrayListC.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayListC.get(i2);
                i2++;
                jSONArray.put(((ServiceInfo) obj2).getServiceId());
            }
            Uo.a(this.$uTraceContext, kotlin.collections.a.I(new Pair("service_id", jSONArray.toString())));
            if (com.pantanal.server.content.sdk.a.l) {
                Ze.a("DecisionCenter", "isSupportChildThread true");
                a.a(a.c, arrayListC, this.$uTraceContext, this.$entranceType);
            } else {
                Ze.a("DecisionCenter", "isSupportChildThread false");
                R8 r8 = R8.a;
                kotlinx.coroutines.android.a aVar = Nf.a;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(arrayListC, this.$uTraceContext, this.$entranceType, null);
                this.label = 1;
                if (kotlinx.coroutines.a.f(aVar, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
