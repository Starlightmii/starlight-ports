package com.oplus.seedling.sdk;

import android.content.Context;
import android.content.res.Configuration;
import com.oplus.channel.server.IUserContext;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.callback.InitCallback;
import com.oplus.seedling.sdk.cardservice.CardServiceEntranceHelper;
import com.oplus.seedling.sdk.entity.EngineType;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.seedling.sdk.plugin.PluginManager;
import com.oplus.seedling.sdk.unlock.UserUnlockManager;
import com.oplus.seedling.sdk.utils.SeedlingIntentUtil;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.InterfaceC0033a8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.S8;
import com.oplus.systemui.plugins.r8.Vh;
import com.oplus.systemui.plugins.r8.Z7;
import dalvik.system.DexClassLoader;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingSdk {
    private static final String INIT_THREAD_NAME = "pcs_plugin_init";
    private static final String TAG = "SeedlingSdkInterface";
    private static volatile IUserContext curUserContext;
    private static Map<String, ? extends Object> extrasDataToEngine;
    private static volatile SeedlingInitConfig initConfig;
    private static Boolean isHostLightColor;
    private static Boolean isHostSupportBlur;
    private static volatile IUserContext preUserContext;
    public static volatile Context sAppContext;
    public static EngineType sEngineType;
    public static final SeedlingSdk INSTANCE = new SeedlingSdk();
    private static boolean enableConfigurationChangeCallback = true;
    private static String entrancePkgName = "";
    private static volatile AtomicBoolean enableInterruptCreatingCard = new AtomicBoolean(false);
    private static AtomicInteger isInitialed = new AtomicInteger(1);
    private static final InterfaceC0033a8 coroutineExceptionHandler = new SeedlingSdk$special$$inlined$CoroutineExceptionHandler$1(Z7.b);
    private static final InterfaceC0206ge interfaceScope$delegate = a.b(new Function0<InterfaceC0172f8>() { // from class: com.oplus.seedling.sdk.SeedlingSdk$interfaceScope$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final InterfaceC0172f8 invoke() {
            return SeedlingSdk.INSTANCE.initInterfaceScope();
        }
    });
    private static volatile AtomicBoolean isQuit = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes2.dex */
    public static final class InitStatus {
        public static final int INITED = 2;
        public static final InitStatus INSTANCE = new InitStatus();
        public static final int NOT_INITED = 1;

        private InitStatus() {
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$init$1, reason: invalid class name and case insensitive filesystem */
    @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$init$1", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C00111 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ EngineType $engineType;
        final /* synthetic */ InitCallback $initCallbackWrapper;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00111(Context context, EngineType engineType, InitCallback initCallback, Continuation<? super C00111> continuation) {
            super(2, continuation);
            this.$appContext = context;
            this.$engineType = engineType;
            this.$initCallbackWrapper = initCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00111(this.$appContext, this.$engineType, this.$initCallbackWrapper, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((C00111) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
            SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
            int i = seedlingSdk.isInitialed$pantanal_client_release().get();
            if (i == 1) {
                ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, "init(),NOT_INITED,doInit", false, null, false, 0, false, null, 252, null);
                seedlingSdk.doInit(this.$appContext, this.$engineType, this.$initCallbackWrapper);
            } else if (i == 2) {
                if (seedlingSdk.checkIfNeedReInit()) {
                    Oh oh = Oh.b;
                    ILog.DefaultImpls.i$default(oh, SeedlingSdk.TAG, "init(), INITED,but need reinit,do release first.", false, null, false, 0, false, null, 252, null);
                    PluginManager.Companion.getSInstance().release();
                    seedlingSdk.isInitialed$pantanal_client_release().set(1);
                    ILog.DefaultImpls.i$default(oh, SeedlingSdk.TAG, "init(), release done,change state to NOT_INITED", false, null, false, 0, false, null, 252, null);
                    seedlingSdk.doInit(this.$appContext, this.$engineType, this.$initCallbackWrapper);
                } else {
                    ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, "SeedlingSdk interface already initialed,just notify success!", false, null, false, 0, false, null, 252, null);
                    this.$initCallbackWrapper.onSuccess();
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSeedlingSupport$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$isSeedlingSupport$2", f = "SeedlingSdk.kt", i = {}, l = {511}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSeedlingSupport$2$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$isSeedlingSupport$2$1", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Boolean, Unit> $callback;
            final /* synthetic */ Context $context;
            final /* synthetic */ boolean $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Context context, boolean z, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$result = z;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$context, this.$result, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b.b(obj);
                ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, "callback isSeedlingSupport, finally to entrancePkgName:" + this.$context.getPackageName() + ", isSeedlingSupport:" + this.$result, false, null, false, 0, false, null, 252, null);
                AbstractC0212gk.a("panta:sdk:isSeedlingSupport.callback");
                this.$callback.invoke(Boxing.boxBoolean(this.$result));
                AbstractC0212gk.b();
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Context context, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                b.b(obj);
                SeedlingSdk.INSTANCE.handleSaveContext(this.$context, "isSeedlingSupport with callback.");
                boolean zQueryIsSeedlingSupport$pantanal_client_release = SeedlingIntentUtil.queryIsSeedlingSupport$pantanal_client_release(this.$context);
                R8 r8 = R8.a;
                kotlinx.coroutines.android.a aVar = Nf.a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, zQueryIsSeedlingSupport$pantanal_client_release, this.$callback, null);
                this.label = 1;
                if (kotlinx.coroutines.a.f(aVar, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2", f = "SeedlingSdk.kt", i = {}, l = {586, 596}, m = "invokeSuspend", n = {}, s = {})
    public static final class C00122 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$1", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Boolean, Unit> $callback;
            final /* synthetic */ Context $context;
            final /* synthetic */ String $preMsg;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(String str, Context context, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$preMsg = str;
                this.$context = context;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$preMsg, this.$context, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b.b(obj);
                ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, this.$preMsg + ", finally to entrancePkgName:" + this.$context.getPackageName() + ", isSupportFluidCloud:false, because is not userUnlocked", false, null, false, 0, false, null, 252, null);
                this.$callback.invoke(Boxing.boxBoolean(false));
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$2, reason: invalid class name and collision with other inner class name */
        @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$2", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00032 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Boolean, Unit> $callback;
            final /* synthetic */ Context $context;
            final /* synthetic */ String $preMsg;
            final /* synthetic */ boolean $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00032(String str, Context context, boolean z, Function1<? super Boolean, Unit> function1, Continuation<? super C00032> continuation) {
                super(2, continuation);
                this.$preMsg = str;
                this.$context = context;
                this.$result = z;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00032(this.$preMsg, this.$context, this.$result, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                return ((C00032) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b.b(obj);
                ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, this.$preMsg + ", finally to entrancePkgName:" + this.$context.getPackageName() + ", isSupportFluidCloud:" + this.$result, false, null, false, 0, false, null, 252, null);
                AbstractC0212gk.a("panta:sdk:isSupportFluidCloud.callback");
                this.$callback.invoke(Boxing.boxBoolean(this.$result));
                AbstractC0212gk.b();
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C00122(Context context, Function1<? super Boolean, Unit> function1, Continuation<? super C00122> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00122(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((C00122) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
        
            if (kotlinx.coroutines.a.f(r13, r2, r12) == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
        
            if (kotlinx.coroutines.a.f(r13, r6, r12) == r1) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                r0 = 1
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r12.label
                r3 = 2
                if (r2 == 0) goto L1e
                if (r2 == r0) goto L1a
                if (r2 != r3) goto L12
                kotlin.b.b(r13)
                goto L77
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1a:
                kotlin.b.b(r13)
                goto L54
            L1e:
                kotlin.b.b(r13)
                com.oplus.seedling.sdk.SeedlingSdk r13 = com.oplus.seedling.sdk.SeedlingSdk.INSTANCE
                android.content.Context r2 = r12.$context
                java.lang.String r4 = "isSupportFluidCloud"
                com.oplus.seedling.sdk.SeedlingSdk.access$handleSaveContext(r13, r2, r4)
                android.content.Context r13 = r12.$context
                boolean r13 = com.oplus.seedling.sdk.utils.SeedlingIntentUtil.isUserUnlocked(r13)
                r2 = r13 ^ 1
                com.oplus.seedling.sdk.unlock.UserUnlockManager r4 = com.oplus.seedling.sdk.unlock.UserUnlockManager.INSTANCE
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r5 = r12.$callback
                r4.init(r5, r2)
                java.lang.String r7 = "callback normal context, isSupportFluidCloud"
                if (r13 != 0) goto L57
                com.oplus.systemui.plugins.r8.R8 r13 = com.oplus.systemui.plugins.r8.R8.a
                kotlinx.coroutines.android.a r13 = com.oplus.systemui.plugins.r8.Nf.a
                com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$1 r2 = new com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$1
                android.content.Context r3 = r12.$context
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r4 = r12.$callback
                r5 = 0
                r2.<init>(r7, r3, r4, r5)
                r12.label = r0
                java.lang.Object r12 = kotlinx.coroutines.a.f(r13, r2, r12)
                if (r12 != r1) goto L54
                goto L76
            L54:
                kotlin.Unit r12 = kotlin.Unit.a
                return r12
            L57:
                r4.release()
                android.content.Context r13 = r12.$context
                boolean r9 = com.oplus.seedling.sdk.utils.SeedlingIntentUtil.queryIsSupportFluidCloud$pantanal_client_release(r13)
                com.oplus.systemui.plugins.r8.R8 r13 = com.oplus.systemui.plugins.r8.R8.a
                kotlinx.coroutines.android.a r13 = com.oplus.systemui.plugins.r8.Nf.a
                com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$2 r6 = new com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$2$2
                android.content.Context r8 = r12.$context
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r10 = r12.$callback
                r11 = 0
                r6.<init>(r7, r8, r9, r10, r11)
                r12.label = r3
                java.lang.Object r12 = kotlinx.coroutines.a.f(r13, r6, r12)
                if (r12 != r1) goto L77
            L76:
                return r1
            L77:
                kotlin.Unit r12 = kotlin.Unit.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.seedling.sdk.SeedlingSdk.C00122.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3", f = "SeedlingSdk.kt", i = {}, l = {633, 647}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ IUserContext $userContext;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3$1", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Boolean, Unit> $callback;
            final /* synthetic */ String $preMsg;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(String str, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$preMsg = str;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$preMsg, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b.b(obj);
                ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, this.$preMsg + ", finally to entrancePkgName:" + SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release() + ", isSupportFluidCloud:false, because is not userUnlocked", false, null, false, 0, false, null, 252, null);
                this.$callback.invoke(Boxing.boxBoolean(false));
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3$2, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$isSupportFluidCloud$3$2", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Boolean, Unit> $callback;
            final /* synthetic */ String $preMsg;
            final /* synthetic */ boolean $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(String str, boolean z, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$preMsg = str;
                this.$result = z;
                this.$callback = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$preMsg, this.$result, this.$callback, continuation);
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
                b.b(obj);
                ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, this.$preMsg + ", finally to entrancePkgName:" + SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release() + ", isSupportFluidCloud:" + this.$result, false, null, false, 0, false, null, 252, null);
                AbstractC0212gk.a("panta:sdk:isSupportFluidCloud.callback");
                this.$callback.invoke(Boxing.boxBoolean(this.$result));
                AbstractC0212gk.b();
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(IUserContext iUserContext, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$userContext = iUserContext;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$userContext, this.$callback, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
        
            if (kotlinx.coroutines.a.f(r3, r4, r21) == r2) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x00c6, code lost:
        
            if (kotlinx.coroutines.a.f(r3, r5, r21) == r2) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.seedling.sdk.SeedlingSdk.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$quit$1, reason: invalid class name and case insensitive filesystem */
    @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$quit$1", f = "SeedlingSdk.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, s = {})
    public static final class C00131 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;

        public C00131(Continuation<? super C00131> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00131(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((C00131) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                b.b(obj);
                ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, "begin PluginManager.sInstance.quit()", false, null, false, 0, false, null, 252, null);
                PluginManager sInstance = PluginManager.Companion.getSInstance();
                this.label = 1;
                if (sInstance.quit$pantanal_client_release(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.SeedlingSdk$release$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$release$1", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C00141 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $method;
        final /* synthetic */ long $startTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00141(String str, long j, Continuation<? super C00141> continuation) {
            super(2, continuation);
            this.$method = str;
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00141(this.$method, this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((C00141) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
            Oh oh = Oh.b;
            ILog.DefaultImpls.i$default(oh, SeedlingSdk.TAG, com.heytap.log.a.f(this.$method, " Start release. in launch"), false, null, false, 0, false, null, 252, null);
            PluginManager.Companion.getSInstance().release();
            ILog.DefaultImpls.i$default(oh, SeedlingSdk.TAG, this.$method + " End release. in launch,cost " + (System.currentTimeMillis() - this.$startTime) + "ms", false, null, false, 0, false, null, 252, null);
            return Unit.a;
        }
    }

    private SeedlingSdk() {
    }

    private final InitCallback buildInitCallbackWrapper(final InitCallback initCallback) {
        return new InitCallback() { // from class: com.oplus.seedling.sdk.SeedlingSdk.buildInitCallbackWrapper.1
            @Override // com.oplus.seedling.sdk.callback.InitCallback
            public void onFailed(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                R8 r8 = R8.a;
                kotlinx.coroutines.a.d(AbstractC0200g8.a(Nf.a), null, new SeedlingSdk$buildInitCallbackWrapper$1$onFailed$1(i, errorMsg, initCallback, null), 3);
            }

            @Override // com.oplus.seedling.sdk.seedling.IPluginUpdateObserver
            public void onPluginCheckUpdateResult(int i, int i2, int i3, long j) {
                ILog.DefaultImpls.i$default(Oh.b, SeedlingSdk.TAG, com.heytap.log.a.B("onPluginCheckUpdateResult. pkgName:", SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release()), false, null, false, 0, false, null, 252, null);
                R8 r8 = R8.a;
                kotlinx.coroutines.a.d(AbstractC0200g8.a(Nf.a), null, new SeedlingSdk$buildInitCallbackWrapper$1$onPluginCheckUpdateResult$1(initCallback, i, i2, i3, j, null), 3);
            }

            @Override // com.oplus.seedling.sdk.callback.InitCallback
            public void onSuccess() {
                R8 r8 = R8.a;
                kotlinx.coroutines.a.d(AbstractC0200g8.a(Nf.a), null, new SeedlingSdk$buildInitCallbackWrapper$1$onSuccess$1(initCallback, null), 3);
            }

            @Override // com.oplus.seedling.sdk.seedling.IPluginUpdateObserver
            public void onPluginCheckUpdateResult(int i, int i2) {
                Oh oh = Oh.b;
                StringBuilder sbL = com.heytap.log.a.l(i, "onPluginCheckUpdateResult, pkgName:", SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release(), ", status=", ", pluginType=");
                sbL.append(i2);
                ILog.DefaultImpls.i$default(oh, SeedlingSdk.TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
                initCallback.onPluginCheckUpdateResult(i, i2);
            }
        };
    }

    private final void checkEngineType(EngineType engineType) {
        if (sEngineType == null) {
            setSEngineType$pantanal_client_release(engineType);
            return;
        }
        if (getSEngineType$pantanal_client_release() != engineType) {
            String str = "init different engine type, before " + getSEngineType$pantanal_client_release() + " now " + engineType;
            setSEngineType$pantanal_client_release(engineType);
            ILog.DefaultImpls.w$default(Oh.b, TAG, str, false, null, false, 0, false, null, 252, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkIfNeedReInit() {
        if (preUserContext == null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "checkIfNeedReInit,preUserContext is null,no need reinit", false, null, false, 0, false, null, 252, null);
            return false;
        }
        IUserContext iUserContext = preUserContext;
        int userId = iUserContext != null ? iUserContext.getUserId() : -1;
        IUserContext iUserContext2 = curUserContext;
        int userId2 = iUserContext2 != null ? iUserContext2.getUserId() : -1;
        if (userId == userId2) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "checkIfNeedReInit,preUserId:" + userId + " == curUserId:" + userId2 + ",no need reinit", false, null, false, 0, false, null, 252, null);
            return false;
        }
        ILog.DefaultImpls.w$default(Oh.b, TAG, "checkIfNeedReInit,preUserId:" + userId + " != curUserId:" + userId2 + ", need reinit!", false, null, false, 0, false, null, 252, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doInit(Context context, EngineType engineType, InitCallback initCallback) {
        handleSaveContext(context, "doInit");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "appContext.packageName");
        entrancePkgName = packageName;
        checkEngineType(engineType);
        String str = entrancePkgName;
        int priority = Thread.currentThread().getPriority();
        SeedlingInitConfig seedlingInitConfig = initConfig;
        StringBuilder sbL = com.heytap.log.a.l(priority, "SeedlingSdk interface start to init, entrancePkgName:", str, ", entranceSdkVersion:1.3.180, 10030180, priority:", ", initConfig:");
        sbL.append(seedlingInitConfig);
        ILog.DefaultImpls.i$default(Oh.b, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
        PluginManager.Companion.getSInstance().init(initCallback, initConfig);
    }

    private final InterfaceC0172f8 getInterfaceScope() {
        return (InterfaceC0172f8) interfaceScope$delegate.getValue();
    }

    private final void handleInitConfig() {
        SeedlingInitConfig seedlingInitConfig;
        Map<String, Object> extrasDataToEngine2;
        Boolean bool = isHostSupportBlur;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            SeedlingInitConfig seedlingInitConfig2 = initConfig;
            if (seedlingInitConfig2 != null) {
                seedlingInitConfig2.setNeedHostHandleCardBg(zBooleanValue);
            }
        }
        Boolean bool2 = isHostLightColor;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            SeedlingInitConfig seedlingInitConfig3 = initConfig;
            if (seedlingInitConfig3 != null) {
                seedlingInitConfig3.setHostLightColor(zBooleanValue2);
            }
        }
        Map<String, ? extends Object> map = extrasDataToEngine;
        if (map == null || (seedlingInitConfig = initConfig) == null || (extrasDataToEngine2 = seedlingInitConfig.getExtrasDataToEngine()) == null) {
            return;
        }
        extrasDataToEngine2.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSaveContext(Context context, String str) {
        String strH = com.heytap.log.a.h("handleSaveContext,initSAppContext, pkgName:", context.getPackageName(), ",called from ", str);
        if (context.getApplicationContext() != null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(strH, ", use applicationContext"), false, null, false, 0, false, null, 252, null);
            context = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context, "{\n            PantaLog.i…licationContext\n        }");
        } else {
            ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(strH, ", use appContext"), false, null, false, 0, false, null, 252, null);
        }
        setSAppContext$pantanal_client_release(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC0172f8 initInterfaceScope() {
        S8 s8 = new S8(1);
        InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.thread.a.a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 120L, TimeUnit.SECONDS, new LinkedBlockingQueue(), s8);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return AbstractC0200g8.a(new C0369ma(threadPoolExecutor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread initInterfaceScope$lambda$2(Runnable runnable) {
        Thread thread = new Thread(runnable, INIT_THREAD_NAME);
        thread.setPriority(10);
        return thread;
    }

    @JvmStatic
    public static final boolean isSeedlingSupport(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isQuit.get()) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, " entrance is quit return false", false, null, false, 0, false, null, 252, null);
            return false;
        }
        INSTANCE.handleSaveContext(context, "isSeedlingSupport");
        boolean zQueryIsSeedlingSupport$pantanal_client_release = SeedlingIntentUtil.queryIsSeedlingSupport$pantanal_client_release(context);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "isSeedlingSupport, finally to entrancePkgName:" + context.getPackageName() + ", isSeedlingSupport:" + zQueryIsSeedlingSupport$pantanal_client_release, false, null, false, 0, false, null, 252, null);
        return zQueryIsSeedlingSupport$pantanal_client_release;
    }

    @JvmStatic
    public static final boolean isSupportFluidCloud(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isQuit.get()) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, " entrance is quit return false", false, null, false, 0, false, null, 252, null);
            return false;
        }
        INSTANCE.handleSaveContext(context, "isSupportFluidCloud");
        boolean zQueryIsSupportFluidCloud$pantanal_client_release = SeedlingIntentUtil.queryIsSupportFluidCloud$pantanal_client_release(context);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "isSupportFluidCloud, finally to entrancePkgName:" + context.getPackageName() + ", isSupportFluidCloud:" + zQueryIsSupportFluidCloud$pantanal_client_release, false, null, false, 0, false, null, 252, null);
        return zQueryIsSupportFluidCloud$pantanal_client_release;
    }

    @JvmStatic
    public static final boolean isSupportSystemSendIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isQuit.get()) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, " entrance is quit return false", false, null, false, 0, false, null, 252, null);
            return false;
        }
        INSTANCE.handleSaveContext(context, "isSupportSystemSendIntent");
        boolean zQueryIsSystemSendIntentSupport$pantanal_client_release = SeedlingIntentUtil.queryIsSystemSendIntentSupport$pantanal_client_release(context);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "isSupportSystemSendIntent, finally to entrancePkgName:" + context.getPackageName() + ", isSupportSystemSendIntent:" + zQueryIsSystemSendIntentSupport$pantanal_client_release, false, null, false, 0, false, null, 252, null);
        return zQueryIsSystemSendIntentSupport$pantanal_client_release;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001f A[FALL_THROUGH, RETURN] */
    @JvmStatic
    public static final boolean isSupportTryAgain(int i) {
        switch (i) {
            case 1000:
            case 1001:
            case 1002:
                return true;
            default:
                switch (i) {
                    case 2001:
                    case 2007:
                        return true;
                    default:
                        ILog.DefaultImpls.w$default(Oh.b, TAG, com.heytap.log.a.e(i, "isSupportTryAgain, errorCode:", " is invalid"), false, null, false, 0, false, null, 252, null);
                    case 2002:
                    case 2003:
                    case 2004:
                    case 2005:
                    case 2006:
                        return false;
                }
            case 1003:
                return false;
        }
    }

    @JvmStatic
    public static final void removeIsSupportFluidCloudCallBack(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ILog.DefaultImpls.i$default(Oh.b, TAG, "removeIsSupportFluidCloudCallBack callback= " + callback, false, null, false, 0, false, null, 252, null);
        UserUnlockManager.INSTANCE.removeCallBack(callback);
    }

    public final ISeedlingManager gainSeedlingManager(int i) {
        String str = i + " gainSeedlingManager no callback";
        Oh oh = Oh.b;
        ILog.DefaultImpls.v$default(oh, TAG, com.heytap.log.a.f(str, " begin "), false, null, false, 0, false, null, 252, null);
        if (isInitialed.get() == 2) {
            ILog.DefaultImpls.v$default(oh, TAG, str + " begin isInitialed:" + isInitialed.get(), false, null, false, 0, false, null, 252, null);
            return PluginManager.Companion.getSInstance().gainSeedlingManager(i);
        }
        ILog.DefaultImpls.w$default(oh, TAG, i + " " + str + " invoke failed, since it is not init", false, null, false, 0, false, null, 252, null);
        return null;
    }

    public final IUserContext getCurUserContext$pantanal_client_release() {
        return curUserContext;
    }

    public final boolean getEnableConfigurationChangeCallback() {
        return enableConfigurationChangeCallback;
    }

    public final AtomicBoolean getEnableInterruptCreatingCard$pantanal_client_release() {
        return enableInterruptCreatingCard;
    }

    public final String getEntrancePkgName$pantanal_client_release() {
        return entrancePkgName;
    }

    public final SeedlingInitConfig getInitConfig() {
        return initConfig;
    }

    public final IUserContext getPreUserContext$pantanal_client_release() {
        return preUserContext;
    }

    public final Context getSAppContext$pantanal_client_release() {
        Context context = sAppContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sAppContext");
        return null;
    }

    public final EngineType getSEngineType$pantanal_client_release() {
        EngineType engineType = sEngineType;
        if (engineType != null) {
            return engineType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sEngineType");
        return null;
    }

    public final DexClassLoader getSeedlingPluginClassLoader() {
        return PluginManager.Companion.getSInstance().getSeedlingPluginClassLoader$pantanal_client_release();
    }

    public final void init(IUserContext userContext, EngineType engineType, InitCallback callback) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        preUserContext = curUserContext;
        curUserContext = userContext;
        ILog.DefaultImpls.i$default(Oh.b, TAG, "start to init with userContext, pkgName:" + userContext.getContext().getPackageName() + ", userId:" + userContext.getUserId(), false, null, false, 0, false, null, 252, null);
        init(userContext.getContext(), engineType, callback);
    }

    public final AtomicInteger isInitialed$pantanal_client_release() {
        return isInitialed;
    }

    public final boolean isPluginSupportFeature(int i) {
        if (isInitialed.get() != 2) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "isPluginSupportFeature return false because not initialized", false, null, false, 0, false, null, 252, null);
            return false;
        }
        boolean zIsPluginSupportFeature$pantanal_client_release = PluginManager.Companion.getSInstance().isPluginSupportFeature$pantanal_client_release(i);
        ILog.DefaultImpls.i$default(Oh.b, TAG, "isPluginSupportFeature feature= " + i + ",result= " + zIsPluginSupportFeature$pantanal_client_release, false, null, false, 0, false, null, 252, null);
        return zIsPluginSupportFeature$pantanal_client_release;
    }

    public final AtomicBoolean isQuit$pantanal_client_release() {
        return isQuit;
    }

    public final void notifyConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (isInitialed.get() != 2) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "notifyConfigurationChanged failed,because not init.", false, null, false, 0, false, null, 252, null);
            return;
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "notifyConfigurationChanged newConfig = " + newConfig, false, null, false, 0, false, null, 252, null);
        PluginManager.Companion.getSInstance().dispatchConfigurationChanged$pantanal_client_release(newConfig);
    }

    public final void notifyHostBlurAbilityChanged(boolean z, boolean z2, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        ILog.DefaultImpls.i$default(Oh.b, TAG, "notifyHostBlurAbilityChanged,initState = " + isInitialed.get() + ",isSupportBlur=" + z + ",isLightColor=" + z2 + ",extras = " + extras, false, null, false, 0, false, null, 252, null);
        if (isInitialed.get() == 2) {
            PluginManager.Companion.getSInstance().notifyHostBlurAbilityChanged(z, z2, extras);
        }
        isHostSupportBlur = Boolean.valueOf(z);
        isHostLightColor = Boolean.valueOf(z2);
        extrasDataToEngine = extras;
    }

    public final void notifyInterruptLoadingCard(boolean z) {
        enableInterruptCreatingCard.set(z);
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.j("notifyInterruptLoadingCard，enableInterrupt = ", enableInterruptCreatingCard.get()), false, null, false, 0, false, null, 252, null);
    }

    public final void onTrimMemory(int i) {
        if (isInitialed.get() != 2) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "onTrimMemory invoke failed, since it is not init", false, null, false, 0, false, null, 252, null);
        } else {
            ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.h(i, "onTrimMemory. level = "), false, null, false, 0, false, null, 252, null);
            PluginManager.Companion.getSInstance().onTrimMemory(i);
        }
    }

    public final void quit() {
        ILog.DefaultImpls.i$default(Oh.b, TAG, "quit " + this, false, null, false, 0, false, null, 252, null);
        isQuit.set(true);
        Vh.d(SeedlingSdk.class);
        kotlinx.coroutines.a.d(getInterfaceScope(), null, new C00131(null), 3);
    }

    public final void release() {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, AbstractC0517rj.h(isInitialed.get(), "release begin before compareAndSet, isInitialed:"), false, null, false, 0, false, null, 252, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isInitialed.compareAndSet(2, 1)) {
            ILog.DefaultImpls.i$default(oh, TAG, AbstractC0517rj.h(isInitialed.get(), "release begin launch, isInitialed:"), false, null, false, 0, false, null, 252, null);
            kotlinx.coroutines.a.d(getInterfaceScope(), null, new C00141("release", jCurrentTimeMillis, null), 3);
            SeedlingInitConfig seedlingInitConfig = initConfig;
            if (seedlingInitConfig != null && seedlingInitConfig.getShouldNotifyCardServiceToInit()) {
                Context sAppContext$pantanal_client_release = getSAppContext$pantanal_client_release();
                SeedlingInitConfig seedlingInitConfig2 = initConfig;
                CardServiceEntranceHelper.requestDoReleaseInCardService(getSAppContext$pantanal_client_release(), Vh.c(sAppContext$pantanal_client_release, seedlingInitConfig2 != null ? seedlingInitConfig2.getEntranceAuthorityName() : null));
            }
            enableInterruptCreatingCard.set(false);
        } else {
            ILog.DefaultImpls.i$default(oh, TAG, "release fail, because has already release, just ignore", false, null, false, 0, false, null, 252, null);
        }
        isHostSupportBlur = null;
        isHostLightColor = null;
        extrasDataToEngine = null;
    }

    public final void setCurUserContext$pantanal_client_release(IUserContext iUserContext) {
        curUserContext = iUserContext;
    }

    public final void setEnableConfigurationChangeCallback(boolean z) {
        if (z) {
            PluginManager.Companion.getSInstance().registerPluginContextConfigChange$pantanal_client_release();
        } else {
            PluginManager.Companion.getSInstance().unregisterPluginContextConfigChange$pantanal_client_release();
        }
        enableConfigurationChangeCallback = z;
    }

    public final void setEnableInterruptCreatingCard$pantanal_client_release(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        enableInterruptCreatingCard = atomicBoolean;
    }

    public final void setEntrancePkgName$pantanal_client_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        entrancePkgName = str;
    }

    public final void setInitialed$pantanal_client_release(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        isInitialed = atomicInteger;
    }

    public final void setPreUserContext$pantanal_client_release(IUserContext iUserContext) {
        preUserContext = iUserContext;
    }

    public final void setQuit$pantanal_client_release(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        isQuit = atomicBoolean;
    }

    public final void setSAppContext$pantanal_client_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        sAppContext = context;
    }

    public final void setSEngineType$pantanal_client_release(EngineType engineType) {
        Intrinsics.checkNotNullParameter(engineType, "<set-?>");
        sEngineType = engineType;
    }

    public final boolean shouldInterruptCreatingCard() {
        boolean z = enableInterruptCreatingCard.get();
        ILog.DefaultImpls.v$default(Oh.b, TAG, AbstractC0517rj.j("shouldInterruptCreatingCard:", z), false, null, false, 0, false, null, 252, null);
        return z;
    }

    public final void init(IUserContext userContext, SeedlingInitConfig initConfig2, InitCallback initCallback) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(initConfig2, "initConfig");
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        ILog.DefaultImpls.i$default(Oh.b, TAG, "start to init seedlingsdk with userContext = " + userContext + ", userId:" + userContext.getUserId() + ", initConfig:" + initConfig2, false, null, false, 0, false, null, 252, null);
        preUserContext = curUserContext;
        curUserContext = userContext;
        init(userContext.getContext(), initConfig2, initCallback);
    }

    @JvmStatic
    public static final void isSeedlingSupport(Context context, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isQuit.get()) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, " entrance is quit return false", false, null, false, 0, false, null, 252, null);
        } else {
            kotlinx.coroutines.a.d(INSTANCE.getInterfaceScope(), coroutineExceptionHandler, new AnonymousClass2(context, callback, null), 2);
        }
    }

    @JvmStatic
    public static final void isSupportFluidCloud(Context context, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isQuit.get()) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, " entrance is quit return false", false, null, false, 0, false, null, 252, null);
            return;
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "isSupportFluidCloud begin,context = " + context, false, null, false, 0, false, null, 252, null);
        kotlinx.coroutines.a.d(INSTANCE.getInterfaceScope(), coroutineExceptionHandler, new C00122(context, callback, null), 2);
    }

    @JvmStatic
    public static final void isSupportFluidCloud(IUserContext userContext, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Oh oh = Oh.b;
        int userId = userContext.getUserId();
        boolean z = isQuit.get();
        SeedlingSdk seedlingSdk = INSTANCE;
        ILog.DefaultImpls.i$default(oh, TAG, "isSupportFluidCloud begin,userId = " + userId + " " + z + " SeedlingSdk:" + seedlingSdk, false, null, false, 0, false, null, 252, null);
        if (isQuit.get()) {
            ILog.DefaultImpls.w$default(oh, TAG, " entrance is quit return false", false, null, false, 0, false, null, 252, null);
        } else {
            kotlinx.coroutines.a.d(seedlingSdk.getInterfaceScope(), coroutineExceptionHandler, new AnonymousClass3(userContext, callback, null), 2);
        }
    }

    public final void init(Context appContext, SeedlingInitConfig initConfig2, InitCallback initCallback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(initConfig2, "initConfig");
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "init seedlingsdk with config = " + initConfig2, false, null, false, 0, false, null, 252, null);
        initConfig = initConfig2;
        handleInitConfig();
        AbstractC0212gk.a("panta:sdk:SeedlingSdk.init");
        init(appContext, initConfig2.getEngineType(), initCallback);
        AbstractC0212gk.b();
        if (initConfig2.getShouldNotifyCardServiceToInit()) {
            if (isQuit.get()) {
                ILog.DefaultImpls.i$default(oh, TAG, "init with config, sdk is quit", false, null, false, 0, false, null, 252, null);
                return;
            }
            AbstractC0212gk.a("panta:sdk:SeedlingSdk.requestDoInitChannelInCardService");
            CardServiceEntranceHelper.requestDoInitChannelInCardService(appContext, Vh.c(appContext, initConfig2.getEntranceAuthorityName()));
            AbstractC0212gk.b();
            return;
        }
        ILog.DefaultImpls.i$default(oh, TAG, "init with config,no need call card service to init.", false, null, false, 0, false, null, 252, null);
    }

    public final void init(Context appContext, EngineType engineType, InitCallback entranceCallBack) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(entranceCallBack, "entranceCallBack");
        InitCallback initCallbackBuildInitCallbackWrapper = buildInitCallbackWrapper(entranceCallBack);
        if (isQuit.get()) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "init with engineType, sdk is quit", false, null, false, 0, false, null, 252, null);
            return;
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, "SeedlingSdk begin init,engineType = " + engineType, false, null, false, 0, false, null, 252, null);
        kotlinx.coroutines.a.d(getInterfaceScope(), null, new C00111(appContext, engineType, initCallbackBuildInitCallbackWrapper, null), 3);
    }
}
