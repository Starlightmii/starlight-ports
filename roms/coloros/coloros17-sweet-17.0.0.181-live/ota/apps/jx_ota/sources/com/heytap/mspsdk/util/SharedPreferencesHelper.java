package com.heytap.mspsdk.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.heytap.mspsdk.log.MspLog;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SharedPreferencesHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "SharedPreferencesHelper";
    private SharedPreferences.Editor mEditor = null;
    private SharedPreferences mSharedPreferences;

    public SharedPreferencesHelper(Context context, String str, int i9) {
        this.mSharedPreferences = context.getApplicationContext().getSharedPreferences(str, i9);
    }

    public void apply() {
        SharedPreferences.Editor editor = this.mEditor;
        if (editor != null) {
            editor.apply();
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public void commit() {
        SharedPreferences.Editor editor = this.mEditor;
        if (editor != null) {
            editor.commit();
        }
    }

    public Map<String, Object> getAll() {
        try {
            return this.mSharedPreferences.getAll();
        } catch (Exception e3) {
            MspLog.e(TAG, e3.getMessage());
            return null;
        }
    }

    public Set<String> getStringSet(String str, Set<String> set) {
        return this.mSharedPreferences.getStringSet(str, set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getValue(String str, T t4) {
        Object stringSet;
        if (t4 instanceof Boolean) {
            stringSet = Boolean.valueOf(this.mSharedPreferences.getBoolean(str, ((Boolean) t4).booleanValue()));
        } else if (t4 instanceof Float) {
            stringSet = Float.valueOf(this.mSharedPreferences.getFloat(str, ((Float) t4).floatValue()));
        } else if (t4 instanceof Integer) {
            stringSet = Integer.valueOf(this.mSharedPreferences.getInt(str, ((Integer) t4).intValue()));
        } else if (t4 instanceof Long) {
            stringSet = Long.valueOf(this.mSharedPreferences.getLong(str, ((Long) t4).longValue()));
        } else {
            stringSet = t4 instanceof Set ? this.mSharedPreferences.getStringSet(str, (Set) t4) : this.mSharedPreferences.getString(str, (String) t4);
        }
        return stringSet == null ? t4 : (T) stringSet;
    }

    @SuppressLint({"CommitPrefEdits"})
    public SharedPreferencesHelper putValue(String str, Object obj) {
        if (this.mEditor == null) {
            this.mEditor = this.mSharedPreferences.edit();
        }
        if (obj instanceof Boolean) {
            this.mEditor.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            this.mEditor.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Integer) {
            this.mEditor.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            this.mEditor.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Set) {
            this.mEditor.putStringSet(str, (Set) obj);
        } else {
            this.mEditor.putString(str, (String) obj);
        }
        return this;
    }

    @SuppressLint({"CommitPrefEdits"})
    public SharedPreferencesHelper putValues(String str, Set<String> set) {
        if (this.mEditor == null) {
            this.mEditor = this.mSharedPreferences.edit();
        }
        this.mEditor.putStringSet(str, set);
        return this;
    }

    @SuppressLint({"CommitPrefEdits"})
    public SharedPreferencesHelper removeValue(String str) {
        if (this.mEditor == null) {
            this.mEditor = this.mSharedPreferences.edit();
        }
        this.mEditor.remove(str);
        return this;
    }
}
