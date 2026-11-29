package com.oplus.settingstilelib.application;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.view.e;
import dc.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OplusDynamicProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8349a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8350b = new ArrayList();

    public abstract List a();

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        Log.i("OplusDynamicProvider", providerInfo.authority);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        StringBuilder sbL = a.l("Provider call, method = ", str, ", uriStr = ", str2, ", bundle = ");
        sbL.append(bundle);
        Log.d("OplusDynamicProvider", sbL.toString());
        Bundle bundle2 = new Bundle();
        String string = bundle != null ? bundle.getString("com.android.settings.keyhint") : null;
        if (!TextUtils.isEmpty(string)) {
            e.y(this.f8349a.get(string));
            return null;
        }
        if (!"getSwitchData".equals(str)) {
            return null;
        }
        bundle2.putParcelableList("switch_data", this.f8350b);
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        getContext();
        List listA = a();
        if (listA == null || listA.isEmpty()) {
            return true;
        }
        Iterator it = listA.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        Log.d("OplusDynamicProvider", "Open file, uri = " + uri.toString());
        List<String> pathSegments = uri.getPathSegments();
        String str2 = (pathSegments == null || pathSegments.size() <= 0) ? null : pathSegments.get(0);
        if (TextUtils.isEmpty(str2) || this.f8349a.get(str2) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }
}
