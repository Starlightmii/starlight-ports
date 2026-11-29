package com.oplus.systemui.plugins.r8;

import android.database.Cursor;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0146ea {
    public long a = 0;

    @InterfaceC0105co
    public long moduleId = 0;

    @InterfaceC0105co
    public long eventTime = 0;

    @InterfaceC0105co
    public String exception = "";

    @InterfaceC0105co
    public long count = 1;

    @InterfaceC0105co
    public String moduleVersion = "";

    @InterfaceC0105co
    public String md5 = "";

    @InterfaceC0105co
    public String kvProperties = "";

    public static C0146ea a(Cursor cursor) {
        C0146ea c0146ea = new C0146ea();
        c0146ea.a = cursor.getLong(cursor.getColumnIndex("_id"));
        c0146ea.moduleId = cursor.getLong(cursor.getColumnIndex("module_id"));
        c0146ea.eventTime = cursor.getLong(cursor.getColumnIndex("event_time"));
        c0146ea.exception = cursor.getString(cursor.getColumnIndex("exception"));
        c0146ea.count = cursor.getLong(cursor.getColumnIndex("count"));
        c0146ea.moduleVersion = cursor.getString(cursor.getColumnIndex("module_version"));
        c0146ea.md5 = cursor.getString(cursor.getColumnIndex("md5"));
        c0146ea.kvProperties = cursor.getString(cursor.getColumnIndex("kv_properties"));
        return c0146ea;
    }
}
