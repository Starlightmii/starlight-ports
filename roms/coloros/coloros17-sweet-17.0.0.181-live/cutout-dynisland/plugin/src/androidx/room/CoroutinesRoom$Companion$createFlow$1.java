package androidx.room;

import com.oplus.systemui.plugins.r8.AbstractC0188fo;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.C0228h8;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.InterfaceC0087c6;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.Vj;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.c;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion$createFlow$1", f = "CoroutinesRoom.kt", i = {}, l = {EntranceTypeKt.ENTRANCE_HOST_ID_CALENDAR}, m = "invokeSuspend", n = {}, s = {})
final class CoroutinesRoom$Companion$createFlow$1 extends SuspendLambda implements Function2<Ra, Continuation<? super Unit>, Object> {
    final /* synthetic */ Callable<Object> $callable;
    final /* synthetic */ Vj $db;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ String[] $tableNames;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$createFlow$1$1, reason: invalid class name */
    @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1", f = "CoroutinesRoom.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ra $$this$flow;
        final /* synthetic */ Callable<Object> $callable;
        final /* synthetic */ Vj $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ String[] $tableNames;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1, reason: invalid class name and collision with other inner class name */
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1", f = "CoroutinesRoom.kt", i = {}, l = {127, 129}, m = "invokeSuspend", n = {}, s = {})
        final class C00021 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            final /* synthetic */ Callable<Object> $callable;
            final /* synthetic */ Vj $db;
            final /* synthetic */ C0228h8 $observer;
            final /* synthetic */ InterfaceC0087c6 $observerChannel;
            final /* synthetic */ InterfaceC0087c6 $resultChannel;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00021(Vj vj, C0228h8 c0228h8, InterfaceC0087c6 interfaceC0087c6, Callable callable, InterfaceC0087c6 interfaceC0087c7, Continuation continuation) {
                super(2, continuation);
                this.$db = vj;
                this.$observer = c0228h8;
                this.$observerChannel = interfaceC0087c6;
                this.$callable = callable;
                this.$resultChannel = interfaceC0087c7;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00021(this.$db, this.$observer, this.$observerChannel, this.$callable, this.$resultChannel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                return ((C00021) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
            }

            /* JADX WARN: Code duplicated, block: B:62:0x0123 A[Catch: all -> 0x0019, PHI: r2
              0x0123: PHI (r2v10 com.oplus.systemui.plugins.r8.p3) = 
              (r2v6 com.oplus.systemui.plugins.r8.p3)
              (r2v9 com.oplus.systemui.plugins.r8.p3)
              (r2v14 com.oplus.systemui.plugins.r8.p3)
             binds: [B:61:0x011d, B:68:0x0149, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0014, B:62:0x0123, B:65:0x012e, B:67:0x0136, B:14:0x0028, B:61:0x011d), top: B:79:0x000a }] */
            /* JADX WARN: Code duplicated, block: B:64:0x012d  */
            /* JADX WARN: Code duplicated, block: B:65:0x012e A[Catch: all -> 0x0019, PHI: r2 r5
              0x012e: PHI (r2v9 com.oplus.systemui.plugins.r8.p3) = (r2v10 com.oplus.systemui.plugins.r8.p3), (r2v12 com.oplus.systemui.plugins.r8.p3) binds: [B:63:0x012b, B:15:0x002b] A[DONT_GENERATE, DONT_INLINE]
              0x012e: PHI (r5v12 java.lang.Object) = (r5v18 java.lang.Object), (r5v19 java.lang.Object) binds: [B:63:0x012b, B:15:0x002b] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0014, B:62:0x0123, B:65:0x012e, B:67:0x0136, B:14:0x0028, B:61:0x011d), top: B:79:0x000a }] */
            /* JADX WARN: Code duplicated, block: B:67:0x0136 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0014, B:62:0x0123, B:65:0x012e, B:67:0x0136, B:14:0x0028, B:61:0x011d), top: B:79:0x000a }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0149 -> B:62:0x0123). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                /*
                    Method dump skipped, instruction units count: 361
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.CoroutinesRoom$Companion$createFlow$1.AnonymousClass1.C00021.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Vj vj, Ra ra, String[] strArr, Callable callable, Continuation continuation) {
            super(2, continuation);
            this.$inTransaction = z;
            this.$db = vj;
            this.$$this$flow = ra;
            this.$tableNames = strArr;
            this.$callable = callable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$inTransaction, this.$db, this.$$this$flow, this.$tableNames, this.$callable, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                b.b(obj);
                InterfaceC0172f8 interfaceC0172f8 = (InterfaceC0172f8) this.L$0;
                kotlinx.coroutines.channels.a aVarA = AbstractC0324kl.a(-1, null, 6);
                C0228h8 c0228h8 = new C0228h8(this.$tableNames, aVarA);
                Object obj2 = Unit.a;
                aVarA.g(obj2);
                if (interfaceC0172f8.d().get(AbstractC0188fo.b) != null) {
                    throw new ClassCastException();
                }
                if (this.$inTransaction) {
                    Vj vj = this.$db;
                    Intrinsics.checkNotNullParameter(vj, "<this>");
                    Map<String, Object> backingFieldMap = vj.getBackingFieldMap();
                    Intrinsics.checkNotNullExpressionValue(backingFieldMap, "backingFieldMap");
                    Object c0369ma = backingFieldMap.get("TransactionDispatcher");
                    if (c0369ma == null) {
                        Executor transactionExecutor = vj.getTransactionExecutor();
                        Intrinsics.checkNotNullExpressionValue(transactionExecutor, "transactionExecutor");
                        c0369ma = new C0369ma(transactionExecutor);
                        backingFieldMap.put("TransactionDispatcher", c0369ma);
                    }
                    cVar = (c) c0369ma;
                } else {
                    Vj vj2 = this.$db;
                    Intrinsics.checkNotNullParameter(vj2, "<this>");
                    Map<String, Object> backingFieldMap2 = vj2.getBackingFieldMap();
                    Intrinsics.checkNotNullExpressionValue(backingFieldMap2, "backingFieldMap");
                    Object c0369ma2 = backingFieldMap2.get("QueryDispatcher");
                    if (c0369ma2 == null) {
                        Executor queryExecutor = vj2.getQueryExecutor();
                        Intrinsics.checkNotNullExpressionValue(queryExecutor, "queryExecutor");
                        c0369ma2 = new C0369ma(queryExecutor);
                        backingFieldMap2.put("QueryDispatcher", c0369ma2);
                    }
                    cVar = (c) c0369ma2;
                }
                c cVar2 = cVar;
                kotlinx.coroutines.channels.a aVarA2 = AbstractC0324kl.a(0, null, 7);
                kotlinx.coroutines.a.d(interfaceC0172f8, cVar2, new C00021(this.$db, c0228h8, aVarA, this.$callable, aVarA2, null), 2);
                Ra ra = this.$$this$flow;
                this.label = 1;
                Object objD = kotlinx.coroutines.flow.c.d(ra, aVarA2, true, this);
                if (objD == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    obj2 = objD;
                }
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesRoom$Companion$createFlow$1(boolean z, Vj vj, String[] strArr, Callable callable, Continuation continuation) {
        super(2, continuation);
        this.$inTransaction = z;
        this.$db = vj;
        this.$tableNames = strArr;
        this.$callable = callable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CoroutinesRoom$Companion$createFlow$1 coroutinesRoom$Companion$createFlow$1 = new CoroutinesRoom$Companion$createFlow$1(this.$inTransaction, this.$db, this.$tableNames, this.$callable, continuation);
        coroutinesRoom$Companion$createFlow$1.L$0 = obj;
        return coroutinesRoom$Companion$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Ra ra, Continuation<? super Unit> continuation) {
        return ((CoroutinesRoom$Companion$createFlow$1) create(ra, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            b.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$inTransaction, this.$db, (Ra) this.L$0, this.$tableNames, this.$callable, null);
            this.label = 1;
            if (AbstractC0200g8.d(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
