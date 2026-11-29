package com.oplus.utrace.utils;

import android.content.ContentResolver;
import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public enum SystemSettingsUtils {
    LOG_DEBUG_LEVEL(SystemSettingsAccessor.SettingsTable.SYSTEM, SystemSettingsUtilsKt.LOG_SWITCH_TYPE, null, 4, null);

    private final Uri mAppointUri;
    private final String mKeyName;
    private final SystemSettingsAccessor.SettingsTable mTable;

    SystemSettingsUtils(SystemSettingsAccessor.SettingsTable settingsTable, String str, Uri uri) {
        this.mTable = settingsTable;
        this.mKeyName = str;
        this.mAppointUri = uri;
    }

    private final Uri getAppointUri() {
        return this.mAppointUri;
    }

    public static /* synthetic */ float getFloat$default(SystemSettingsUtils systemSettingsUtils, ContentResolver contentResolver, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFloat");
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return systemSettingsUtils.getFloat(contentResolver, f);
    }

    public static /* synthetic */ int getInt$default(SystemSettingsUtils systemSettingsUtils, ContentResolver contentResolver, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInt");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return systemSettingsUtils.getInt(contentResolver, i);
    }

    public static /* synthetic */ long getLong$default(SystemSettingsUtils systemSettingsUtils, ContentResolver contentResolver, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLong");
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        return systemSettingsUtils.getLong(contentResolver, j);
    }

    public static /* synthetic */ String getString$default(SystemSettingsUtils systemSettingsUtils, ContentResolver contentResolver, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
        }
        if ((i & 2) != 0) {
            str = "";
        }
        return systemSettingsUtils.getString(contentResolver, str);
    }

    private final SystemSettingsAccessor.ITableAccessor getTable() {
        return this.mTable;
    }

    public final float getFloat(ContentResolver cr) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return getFloat$default(this, cr, 0.0f, 2, null);
    }

    public final int getInt(ContentResolver cr) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return getInt$default(this, cr, 0, 2, null);
    }

    public final String getKeyName() {
        return this.mKeyName;
    }

    public final long getLong(ContentResolver cr) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return getLong$default(this, cr, 0L, 2, null);
    }

    public final String getString(ContentResolver cr) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return getString$default(this, cr, null, 2, null);
    }

    public final Uri getUri() {
        Uri appointUri = getAppointUri();
        return appointUri == null ? getTable().getUriFor(getKeyName()) : appointUri;
    }

    public final float getFloat(ContentResolver cr, float f) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return getTable().getFloat(cr, getKeyName(), f);
    }

    public final int getInt(ContentResolver cr, int i) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return getTable().getInt(cr, getKeyName(), i);
    }

    public final long getLong(ContentResolver cr, long j) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return getTable().getLong(cr, getKeyName(), j);
    }

    public final String getString(ContentResolver cr, String def) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        Intrinsics.checkNotNullParameter(def, "def");
        return getTable().getString(cr, getKeyName(), def);
    }

    /* synthetic */ SystemSettingsUtils(SystemSettingsAccessor.SettingsTable settingsTable, String str, Uri uri, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(settingsTable, str, (i & 4) != 0 ? null : uri);
    }
}
