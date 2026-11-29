package com.platform.usercenter.account.ams.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.view.e;
import com.accountservice.g;
import com.accountservice.i0;
import com.accountservice.j0;
import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class AcAccountSdkInitProvider extends ContentProvider {
    public static final a Companion = new a();
    public static final String EXTRA_RESULT = "EXTRA_RESULT";
    public static final String EXTRA_SP_KEY = "EXTRA_SP_KEY";
    public static final String EXTRA_SP_MUST_ENCRYPTED = "EXTRA_SP_MUST_ENCRYPTED";
    public static final String EXTRA_SP_VALUE = "EXTRA_SP_VALUE";
    private static final String TAG = "AcAccountSdkInitProvider";
    private final Lazy lock$delegate = LazyKt.lazy(b.INSTANCE);

    public static final class a {
    }

    public static final class b extends Lambda implements sf.a {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ReentrantReadWriteLock mo43invoke() {
            return new ReentrantReadWriteLock();
        }
    }

    private final Bundle clearCache(String str, Bundle bundle) {
        boolean z10;
        Context context = getContext();
        Bundle bundle2 = new Bundle();
        boolean zA = false;
        if (context == null) {
            AcLogUtil.e(TAG, "clearCache error! context is null");
            bundle2.putBoolean(EXTRA_RESULT, false);
            return bundle2;
        }
        if (bundle != null) {
            try {
                z10 = bundle.getBoolean(EXTRA_SP_MUST_ENCRYPTED, false);
            } catch (Throwable th) {
                AcLogUtil.e(TAG, "clearCache file " + str + " error! " + th);
            }
        } else {
            z10 = false;
        }
        i0 i0VarA = z10 ? j0.a(str, context) : j0.c(str, context);
        String string = bundle != null ? bundle.getString(EXTRA_SP_KEY) : null;
        if (i0VarA != null) {
            zA = string != null ? i0VarA.a(string) : i0VarA.a(context);
        }
        AcLogUtil.i(TAG, "clearCache file " + str + ' ' + zA);
        bundle2.putBoolean(EXTRA_RESULT, zA);
        return bundle2;
    }

    private final ReentrantReadWriteLock getLock() {
        return (ReentrantReadWriteLock) this.lock$delegate.getValue();
    }

    private final Bundle loadFromFile(String str, Bundle bundle) {
        i0 i0VarC;
        if (bundle == null) {
            AcLogUtil.e(TAG, "loadFromFile " + str + " error! extras is null.");
            return null;
        }
        String string = bundle.getString(EXTRA_SP_KEY);
        if (string == null || string.length() == 0) {
            AcLogUtil.e(TAG, "loadFromFile " + str + " error! sp key is null.");
            return null;
        }
        if (bundle.getBoolean(EXTRA_SP_MUST_ENCRYPTED, false)) {
            Context context = getContext();
            j.d(context);
            i0VarC = j0.a(str, context);
        } else {
            Context context2 = getContext();
            j.d(context2);
            i0VarC = j0.c(str, context2);
        }
        String str2 = i0VarC != null ? (String) i0VarC.a(string, "") : null;
        StringBuilder sbV = e.v("loadFromFile ", str, " finish, value is null? ");
        sbV.append(str2 == null || str2.length() == 0);
        AcLogUtil.i(TAG, sbV.toString());
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(EXTRA_RESULT, str2);
        return bundle2;
    }

    private final Bundle saveToFile(String str, Bundle bundle) {
        i0 i0VarC;
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            bundle2.putBoolean(EXTRA_RESULT, false);
            AcLogUtil.e(TAG, "saveToFile " + str + " error! extras is null.");
            return bundle2;
        }
        String string = bundle.getString(EXTRA_SP_KEY);
        if (string == null || string.length() == 0) {
            bundle2.putBoolean(EXTRA_RESULT, false);
            AcLogUtil.e(TAG, "saveToFile " + str + " error! sp key is null.");
            return bundle2;
        }
        String string2 = bundle.getString(EXTRA_SP_VALUE);
        if (string2 == null || string2.length() == 0) {
            bundle2.putBoolean(EXTRA_RESULT, false);
            AcLogUtil.e(TAG, "saveToFile " + str + " error! sp value is null.");
            return bundle2;
        }
        if (bundle.getBoolean(EXTRA_SP_MUST_ENCRYPTED, false)) {
            Context context = getContext();
            j.d(context);
            i0VarC = j0.a(str, context);
        } else {
            Context context2 = getContext();
            j.d(context2);
            i0VarC = j0.c(str, context2);
        }
        boolean zB = i0VarC != null ? i0VarC.b(string, string2) : false;
        AcLogUtil.i(TAG, "write file " + str + ' ' + zB);
        bundle2.putBoolean(EXTRA_RESULT, zB);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String method, String str, Bundle bundle) {
        j.g(method, "method");
        AcLogUtil.i(TAG, "call method: " + method + ", fileName: " + str);
        if (str == null || str.length() == 0) {
            return null;
        }
        int iHashCode = method.hashCode();
        if (iHashCode != 2342118) {
            int i9 = 0;
            if (iHashCode != 2537853) {
                if (iHashCode == 1810940624 && method.equals(MethodConstant.CLEAR_CACHE)) {
                    ReentrantReadWriteLock lock = getLock();
                    ReentrantReadWriteLock.ReadLock lock2 = lock.readLock();
                    int readHoldCount = lock.getWriteHoldCount() == 0 ? lock.getReadHoldCount() : 0;
                    for (int i10 = 0; i10 < readHoldCount; i10++) {
                        lock2.unlock();
                    }
                    ReentrantReadWriteLock.WriteLock writeLock = lock.writeLock();
                    writeLock.lock();
                    try {
                        Bundle bundleClearCache = clearCache(str, bundle);
                        while (i9 < readHoldCount) {
                            lock2.lock();
                            i9++;
                        }
                        return bundleClearCache;
                    } finally {
                        while (i9 < readHoldCount) {
                            lock2.lock();
                            i9++;
                        }
                        writeLock.unlock();
                    }
                }
            } else if (method.equals(MethodConstant.SAVE)) {
                ReentrantReadWriteLock lock3 = getLock();
                ReentrantReadWriteLock.ReadLock lock4 = lock3.readLock();
                int readHoldCount2 = lock3.getWriteHoldCount() == 0 ? lock3.getReadHoldCount() : 0;
                for (int i11 = 0; i11 < readHoldCount2; i11++) {
                    lock4.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock2 = lock3.writeLock();
                writeLock2.lock();
                try {
                    Bundle bundleSaveToFile = saveToFile(str, bundle);
                    while (i9 < readHoldCount2) {
                        lock4.lock();
                        i9++;
                    }
                    return bundleSaveToFile;
                } finally {
                    while (i9 < readHoldCount2) {
                        lock4.lock();
                        i9++;
                    }
                    writeLock2.unlock();
                }
            }
        } else if (method.equals(MethodConstant.LOAD)) {
            ReentrantReadWriteLock.ReadLock lock5 = getLock().readLock();
            lock5.lock();
            try {
                return loadFromFile(str, bundle);
            } finally {
                lock5.unlock();
            }
        }
        return super.call(method, str, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        j.g(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        j.g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        j.g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            AcLogUtil.e(TAG, "initialization context is null ");
            return false;
        }
        StringBuilder sbA = g.a("initialization accountSDKVersion=");
        sbA.append(AcAppHelper.getSdkVersionName());
        sbA.append(" pkg name = ");
        sbA.append(context.getPackageName());
        AcLogUtil.i(TAG, sbA.toString());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        j.g(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        j.g(uri, "uri");
        return 0;
    }
}
