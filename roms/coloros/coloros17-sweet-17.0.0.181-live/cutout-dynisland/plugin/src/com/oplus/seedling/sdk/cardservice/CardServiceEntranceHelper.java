package com.oplus.seedling.sdk.cardservice;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.c;

/* JADX INFO: loaded from: classes2.dex */
public final class CardServiceEntranceHelper {
    private static final String KEY_INIT_ENTRANCE_CHANNEL_RESULT = "initEntranceChannelResult";
    private static final String KEY_RELEASE_ENTRANCE_CHANNEL_RESULT = "releaseEntranceChannelResult";
    private static final String METHOD_INIT_ENTRANCE_CHANNEL = "initEntranceChannel";
    private static final String METHOD_RELEASE_ENTRANCE_CHANNEL = "releaseEntranceChannel";
    private static final String TAG = "CardServiceChannelHelper";
    public static final CardServiceEntranceHelper INSTANCE = new CardServiceEntranceHelper();
    private static final Uri assistantCardServiceUri = Uri.parse("content://com.coloros.assistantscreen.client.provider");
    private static final Uri umsCardServiceUri = Uri.parse("content://com.oplus.pantanal.ums.cardservice.provider.CardServiceClientProvider");

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.cardservice.CardServiceEntranceHelper$callCardServiceProvider$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.seedling.sdk.cardservice.CardServiceEntranceHelper$callCardServiceProvider$1", f = "CardServiceEntranceHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $entranceAuthorityName;
        final /* synthetic */ String $methodName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$methodName = str;
            this.$entranceAuthorityName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$methodName, this.$entranceAuthorityName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0070  */
        /* JADX WARN: Code duplicated, block: B:56:0x013e A[PHI: r7
          0x013e: PHI (r7v9 android.content.ContentProviderClient) = (r7v7 android.content.ContentProviderClient), (r7v10 android.content.ContentProviderClient) binds: [B:55:0x013c, B:60:0x016b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:65:0x01ae  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ContentProviderClient contentProviderClient;
            Bundle bundle;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
            Uri uri = AbstractC0510rc.q(this.$context) ? CardServiceEntranceHelper.umsCardServiceUri : CardServiceEntranceHelper.assistantCardServiceUri;
            Oh oh = Oh.b;
            String str = this.$methodName;
            String str2 = this.$entranceAuthorityName;
            StringBuilder sb = new StringBuilder("callCardServiceProvider,uri = ");
            sb.append(uri);
            sb.append(", methodName=");
            sb.append(str);
            sb.append(",authority = ");
            ILog.DefaultImpls.i$default(oh, CardServiceEntranceHelper.TAG, a.j(sb, str2, ","), false, null, false, 0, false, null, 252, null);
            boolean z = false;
            ContentProviderClient contentProviderClient2 = null;
            try {
                try {
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.$context.getContentResolver().acquireUnstableContentProviderClient(uri);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        try {
                            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(this.$methodName, this.$entranceAuthorityName, null);
                            if (bundleCall == null) {
                                try {
                                    contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                                    try {
                                        ILog.DefaultImpls.w$default(oh, CardServiceEntranceHelper.TAG, "client is null,uri = " + uri, false, null, false, 0, false, null, 252, null);
                                        bundle = null;
                                    } catch (DeadObjectException e) {
                                        e = e;
                                        contentProviderClient2 = contentProviderClient;
                                        ILog.DefaultImpls.w$default(Oh.b, CardServiceEntranceHelper.TAG, "callCardServiceProvider catch DeadObjectException,msg = " + e.getMessage(), false, null, false, 0, false, null, 252, null);
                                        if (contentProviderClient2 != null) {
                                            contentProviderClient2.close();
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        contentProviderClient2 = contentProviderClient;
                                        ILog.DefaultImpls.w$default(Oh.b, CardServiceEntranceHelper.TAG, "callCardServiceProvider failed,msg = " + e.getMessage(), false, null, false, 0, false, null, 252, null);
                                        if (contentProviderClient2 != null) {
                                            contentProviderClient2.close();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        contentProviderClient2 = contentProviderClient;
                                        if (contentProviderClient2 != null) {
                                            contentProviderClient2.close();
                                        }
                                        throw th;
                                    }
                                } catch (DeadObjectException e3) {
                                    e = e3;
                                    contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                                } catch (Exception e4) {
                                    e = e4;
                                    contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                                } catch (Throwable th2) {
                                    th = th2;
                                    contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                                }
                            } else {
                                contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                                bundle = bundleCall;
                            }
                        } catch (DeadObjectException e5) {
                            e = e5;
                            contentProviderClient2 = contentProviderClientAcquireUnstableContentProviderClient;
                            ILog.DefaultImpls.w$default(Oh.b, CardServiceEntranceHelper.TAG, "callCardServiceProvider catch DeadObjectException,msg = " + e.getMessage(), false, null, false, 0, false, null, 252, null);
                            if (contentProviderClient2 != null) {
                                contentProviderClient2.close();
                            }
                            boolean z2 = z;
                            ILog.DefaultImpls.i$default(Oh.b, CardServiceEntranceHelper.TAG, "callCardServiceProvider " + uri + ", method= " + this.$methodName + ",args = " + this.$entranceAuthorityName + ",callResult=" + z2, false, null, false, 0, false, null, 252, null);
                            return Unit.a;
                        } catch (Exception e6) {
                            e = e6;
                            contentProviderClient2 = contentProviderClientAcquireUnstableContentProviderClient;
                            ILog.DefaultImpls.w$default(Oh.b, CardServiceEntranceHelper.TAG, "callCardServiceProvider failed,msg = " + e.getMessage(), false, null, false, 0, false, null, 252, null);
                            if (contentProviderClient2 != null) {
                                contentProviderClient2.close();
                            }
                            boolean z3 = z;
                            ILog.DefaultImpls.i$default(Oh.b, CardServiceEntranceHelper.TAG, "callCardServiceProvider " + uri + ", method= " + this.$methodName + ",args = " + this.$entranceAuthorityName + ",callResult=" + z3, false, null, false, 0, false, null, 252, null);
                            return Unit.a;
                        } catch (Throwable th3) {
                            th = th3;
                            contentProviderClient2 = contentProviderClientAcquireUnstableContentProviderClient;
                            if (contentProviderClient2 != null) {
                                contentProviderClient2.close();
                            }
                            throw th;
                        }
                    } else {
                        contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                        ILog.DefaultImpls.w$default(oh, CardServiceEntranceHelper.TAG, "client is null,uri = " + uri, false, null, false, 0, false, null, 252, null);
                        bundle = null;
                    }
                    if (Intrinsics.areEqual(this.$methodName, CardServiceEntranceHelper.METHOD_INIT_ENTRANCE_CHANNEL)) {
                        if (bundle != null) {
                            z = bundle.getBoolean(CardServiceEntranceHelper.KEY_INIT_ENTRANCE_CHANNEL_RESULT);
                        }
                    } else if (!Intrinsics.areEqual(this.$methodName, CardServiceEntranceHelper.METHOD_RELEASE_ENTRANCE_CHANNEL)) {
                        ILog.DefaultImpls.w$default(oh, CardServiceEntranceHelper.TAG, "not match method = " + this.$methodName, false, null, false, 0, false, null, 252, null);
                    } else if (bundle != null) {
                        z = bundle.getBoolean(CardServiceEntranceHelper.KEY_RELEASE_ENTRANCE_CHANNEL_RESULT);
                    }
                    if (contentProviderClient != null) {
                        contentProviderClient.close();
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (DeadObjectException e7) {
                e = e7;
            } catch (Exception e8) {
                e = e8;
            } catch (Throwable th5) {
                th = th5;
            }
            boolean z4 = z;
            ILog.DefaultImpls.i$default(Oh.b, CardServiceEntranceHelper.TAG, "callCardServiceProvider " + uri + ", method= " + this.$methodName + ",args = " + this.$entranceAuthorityName + ",callResult=" + z4, false, null, false, 0, false, null, 252, null);
            return Unit.a;
        }
    }

    private CardServiceEntranceHelper() {
    }

    @JvmStatic
    public static final void callCardServiceProvider(String methodName, Context context, String entranceAuthorityName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entranceAuthorityName, "entranceAuthorityName");
        kotlinx.coroutines.a.d(AbstractC0200g8.a((c) com.pantanal.fundation.internal.thread.a.b.getValue()), null, new AnonymousClass1(context, methodName, entranceAuthorityName, null), 3);
    }

    @JvmStatic
    public static final void requestDoInitChannelInCardService(Context context, String entranceAuthorityName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entranceAuthorityName, "entranceAuthorityName");
        ILog.DefaultImpls.d$default(Oh.b, TAG, a.B("requestDoInitChannelInCardService，entrance = ", entranceAuthorityName), false, null, false, 0, false, null, 252, null);
        callCardServiceProvider(METHOD_INIT_ENTRANCE_CHANNEL, context, entranceAuthorityName);
    }

    @JvmStatic
    public static final void requestDoReleaseInCardService(Context context, String entranceAuthorityName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entranceAuthorityName, "entranceAuthorityName");
        ILog.DefaultImpls.d$default(Oh.b, TAG, a.B("requestDoReleaseInCardService，entrance=", entranceAuthorityName), false, null, false, 0, false, null, 252, null);
        callCardServiceProvider(METHOD_RELEASE_ENTRANCE_CHANNEL, context, entranceAuthorityName);
    }
}
