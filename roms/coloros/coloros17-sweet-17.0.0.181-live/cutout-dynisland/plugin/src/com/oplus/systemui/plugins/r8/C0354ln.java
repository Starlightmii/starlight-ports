package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0354ln {
    public final Map a;
    public final Set b;
    public final Set c;

    public C0354ln(HashMap map, HashSet hashSet, HashSet hashSet2) {
        this.a = Collections.unmodifiableMap(map);
        this.b = Collections.unmodifiableSet(hashSet);
        this.c = hashSet2 == null ? null : Collections.unmodifiableSet(hashSet2);
    }

    public static ArrayList a(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < count; i++) {
            cursor.moveToPosition(i);
            arrayList.add(new C0298jn(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static C0326kn b(C0509rb c0509rb, String str, boolean z) {
        Cursor cursorZ = c0509rb.z("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorZ.getColumnIndex("seqno");
            int columnIndex2 = cursorZ.getColumnIndex("cid");
            int columnIndex3 = cursorZ.getColumnIndex("name");
            int columnIndex4 = cursorZ.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorZ.moveToNext()) {
                    if (cursorZ.getInt(columnIndex2) >= 0) {
                        int i = cursorZ.getInt(columnIndex);
                        String string = cursorZ.getString(columnIndex3);
                        String str2 = cursorZ.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        treeMap.put(Integer.valueOf(i), string);
                        treeMap2.put(Integer.valueOf(i), str2);
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                ArrayList arrayList2 = new ArrayList(treeMap2.size());
                arrayList2.addAll(treeMap2.values());
                return new C0326kn(str, z, arrayList, arrayList2);
            }
            return null;
        } finally {
            cursorZ.close();
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0354ln)) {
            return false;
        }
        C0354ln c0354ln = (C0354ln) obj;
        c0354ln.getClass();
        Map map = this.a;
        if (map != null) {
            if (!map.equals(c0354ln.a)) {
                return false;
            }
        } else if (c0354ln.a != null) {
            return false;
        }
        Set set2 = this.b;
        if (set2 != null) {
            if (!set2.equals(c0354ln.b)) {
                return false;
            }
        } else if (c0354ln.b != null) {
            return false;
        }
        Set set3 = this.c;
        if (set3 == null || (set = c0354ln.c) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public final int hashCode() {
        int i = 1165627667 * 31;
        Map map = this.a;
        int iHashCode = (i + (map != null ? map.hashCode() : 0)) * 31;
        Set set = this.b;
        return iHashCode + (set != null ? set.hashCode() : 0);
    }

    public final String toString() {
        return "TableInfo{name='UpkEntity', columns=" + this.a + ", foreignKeys=" + this.b + ", indices=" + this.c + '}';
    }
}
