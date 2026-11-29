package com.oplus.channel.server.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.channel.server.ServerChannel;
import com.oplus.channel.server.data.CommandDataManager;
import com.oplus.channel.server.utils.Constants;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.channel.server.utils.WorkHandler;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.RunnableC0337l6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class ChannelServerProvider extends ContentProvider {
    private static final char BATCH_CLIENT_SPLIT = '#';
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "ChannelServerProvider";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: call$lambda-3$lambda-2, reason: not valid java name */
    public static final void m11call$lambda3$lambda2(IServerProvider iServerProvider, String str, Ref.ObjectRef callbackId, byte[] bArr) {
        Intrinsics.checkNotNullParameter(callbackId, "$callbackId");
        iServerProvider.runCallback(str, (String) callbackId.element, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: call$lambda-7$lambda-6$lambda-5, reason: not valid java name */
    public static final void m12call$lambda7$lambda6$lambda5(String callbackId, String str, IServerProvider iServerProvider, byte[] bArr) {
        Intrinsics.checkNotNullExpressionValue(callbackId, "callbackId");
        if (!StringsKt.o(BATCH_CLIENT_SPLIT, callbackId)) {
            iServerProvider.runCallback(str, callbackId, bArr);
            return;
        }
        List listE = StringsKt.E(callbackId, new char[]{BATCH_CLIENT_SPLIT});
        String str2 = (String) L6.d0(listE, 0);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) L6.d0(listE, 1);
        if (str3 != null) {
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                str = str3;
            }
        }
        iServerProvider.runCallback(str, str2, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ContentProvider
    public Bundle call(String method, String str, Bundle bundle) {
        String str2;
        T t;
        Intrinsics.checkNotNullParameter(method, "method");
        Bundle bundle2 = new Bundle();
        Object obj = bundle == null ? null : bundle.get(Constants.RESULT_CALLBACK_ID);
        if (!Intrinsics.areEqual(Constants.METHOD_PULL_COMMAND, method) && !Intrinsics.areEqual(Constants.METHOD_CALLBACK, method) && !Intrinsics.areEqual(Constants.METHOD_BATCH_CALLBACK, method)) {
            bundle2.putInt(Constants.CALL_RESULT, 1);
            bundle2.putInt(Constants.BATCH_CALL_RESULT, 1);
            return bundle2;
        }
        if (str == null) {
            LogUtil.w(TAG, "call, failed with method=[" + method + "], arg=[" + ((Object) str) + ']');
            bundle2.putInt(Constants.CALL_RESULT, 1);
            bundle2.putInt(Constants.BATCH_CALL_RESULT, 1);
            return bundle2;
        }
        IServerProvider serverProviderByAuthority = ServerChannel.INSTANCE.getServerProviderByAuthority(getAuthority());
        if (serverProviderByAuthority == null) {
            LogUtil.w(TAG, "call, failed with server=[" + serverProviderByAuthority + "], arg=[" + ((Object) str) + "], authority=" + getAuthority());
            bundle2.putInt(Constants.CALL_RESULT, 1);
            bundle2.putInt(Constants.BATCH_CALL_RESULT, 1);
            return bundle2;
        }
        if (serverProviderByAuthority.getIdleState() == -1) {
            LogUtil.d(TAG, "call, failed with idle state, return");
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean(Constants.RESULT_IDLE_STATE, true);
            return bundle3;
        }
        int iHashCode = method.hashCode();
        if (iHashCode != -983883450) {
            if (iHashCode != -172220347) {
                if (iHashCode == 544471978 && method.equals(Constants.METHOD_BATCH_CALLBACK)) {
                    if (bundle != null) {
                        String[] stringArray = bundle.getStringArray(Constants.RESULT_CALLBACK_ID_LIST);
                        if (stringArray == null) {
                            stringArray = new String[0];
                        }
                        byte[] byteArray = bundle.getByteArray(Constants.RESULT_CALLBACK_DATA);
                        if (byteArray == null) {
                            LogUtil.w(TAG, "call, failed with data = null method=[" + method + "], clientName=[" + ((Object) str) + "], resultCallBackId=[" + obj + ']');
                            bundle2.putInt(Constants.BATCH_CALL_RESULT, 1);
                            return bundle2;
                        }
                        LogUtil.i(TAG, "call, method=[" + method + "], clientName=[" + ((Object) str) + "], callbackIds=[" + F2.W(stringArray) + "], resultCallBackId=[" + obj + ']');
                        for (String str3 : stringArray) {
                            WorkHandler.Companion.getInstance().post(new RunnableC0337l6(str3, str, serverProviderByAuthority, byteArray));
                        }
                    }
                    bundle2.putInt(Constants.BATCH_CALL_RESULT, 0);
                    return bundle2;
                }
            } else if (method.equals(Constants.METHOD_CALLBACK)) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                String str4 = "";
                objectRef.element = "";
                if (bundle != null) {
                    String string = bundle.getString(Constants.RESULT_CALLBACK_ID);
                    if (string != null) {
                        t = str4;
                        t = string;
                    }
                    t = str4;
                    objectRef.element = t;
                    byte[] byteArray2 = bundle.getByteArray(Constants.RESULT_CALLBACK_DATA);
                    if (byteArray2 == null) {
                        LogUtil.w(TAG, "call, failed with data = null method=[" + method + "], clientName=[" + ((Object) str) + "], resultCallBackId=[" + obj + ']');
                        bundle2.putInt(Constants.CALL_RESULT, 1);
                        return bundle2;
                    }
                    LogUtil.i(TAG, "call, method=[" + method + "], clientName=[" + ((Object) str) + "], resultCallBackId=[" + obj + ']');
                    WorkHandler.Companion.getInstance().post(new RunnableC0337l6(serverProviderByAuthority, str, objectRef, byteArray2, 0));
                }
                bundle2.putInt(Constants.CALL_RESULT, 0);
                return bundle2;
            }
            str2 = Constants.CALL_RESULT;
        } else {
            str2 = Constants.CALL_RESULT;
            if (method.equals(Constants.METHOD_PULL_COMMAND)) {
                LogUtil.i(TAG, "call, method=[" + method + "], clientName=[" + ((Object) str) + "], resultCallBackId=[" + obj + ']');
                CommandDataManager commandDataManager = CommandDataManager.INSTANCE;
                CommandDataManager.CacheCommandData cacheCommandDataQueryCacheCommandData = commandDataManager.queryCacheCommandData(str);
                if (cacheCommandDataQueryCacheCommandData != null) {
                    try {
                        cacheCommandDataQueryCacheCommandData.acquireLock();
                    } finally {
                        if (cacheCommandDataQueryCacheCommandData != null) {
                            cacheCommandDataQueryCacheCommandData.releaseLock();
                        }
                    }
                }
                Bundle bundleEncodeCacheCommandData = cacheCommandDataQueryCacheCommandData == null ? null : cacheCommandDataQueryCacheCommandData.encodeCacheCommandData(str, Constants.METHOD_PULL_COMMAND);
                if (bundleEncodeCacheCommandData == null) {
                    bundleEncodeCacheCommandData = new Bundle();
                }
                bundleEncodeCacheCommandData.putInt(str2, 0);
                bundleEncodeCacheCommandData.putBoolean(Constants.RESULT_BATCH_CALLBACK_SUPPORT, true);
                commandDataManager.removeCachedCommandData(str, Constants.METHOD_PULL_COMMAND);
            }
        }
        bundle2.putInt(str2, 1);
        bundle2.putInt(Constants.BATCH_CALL_RESULT, 1);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public abstract String getAuthority();

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }
}
