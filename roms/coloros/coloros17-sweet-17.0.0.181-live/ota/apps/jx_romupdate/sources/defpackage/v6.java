package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.ota.shelf.NotifyBean;
import com.oplus.ota.shelf.RUSShelfInfo;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Function;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.compressors.FileNameUtil;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v6 implements Function {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ v6(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb A[Catch: all -> 0x00e4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e4, blocks: (B:55:0x00d1, B:57:0x00d7, B:58:0x00df, B:68:0x00f2, B:74:0x00fb), top: B:181:0x00d1, outer: #12 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff A[Catch: Exception -> 0x00f9, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x00f9, blocks: (B:53:0x00c1, B:70:0x00f5, B:76:0x00ff, B:83:0x010e, B:82:0x010b, B:55:0x00d1, B:57:0x00d7, B:58:0x00df, B:68:0x00f2, B:74:0x00fb, B:79:0x0106), top: B:199:0x00c1, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0143  */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x0143, please report this as an issue */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        long j;
        int i;
        String strB;
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return FileNameUtil.lambda$new$0((Map.Entry) obj2, (String) obj);
            default:
                bc bcVar = (bc) obj2;
                RUSShelfInfo rUSShelfInfo = (RUSShelfInfo) obj;
                Context context = (Context) bcVar.c;
                ArrayList arrayList = wd.a;
                int i3 = rUSShelfInfo.j;
                String str = rUSShelfInfo.b;
                int i4 = rUSShelfInfo.i;
                String str2 = rUSShelfInfo.f;
                String str3 = rUSShelfInfo.c;
                boolean zContains = arrayList.contains(Integer.valueOf(i3));
                boolean z = true;
                z = true;
                if (!zContains) {
                    long j2 = 0;
                    try {
                        j = Long.parseLong(rUSShelfInfo.e);
                    } catch (NumberFormatException unused) {
                        j = 0;
                    }
                    if (i4 != 1 || j <= 0) {
                        nb.a("RUSShelfHelper", "type or version error:" + i4 + " ," + j);
                        rUSShelfInfo.j = 206;
                    } else if (TextUtils.isEmpty(str)) {
                        nb.a("RUSShelfHelper", "parse rus info content is null.");
                        rUSShelfInfo.j = 205;
                    } else {
                        try {
                            ZipInputStream zipInputStream = new ZipInputStream(context.getContentResolver().openInputStream(Uri.parse(str)));
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    if (nextEntry != null) {
                                        if (!nextEntry.isDirectory()) {
                                            String str4 = rUSShelfInfo.a;
                                            String name = nextEntry.getName();
                                            if (!TextUtils.isEmpty(str4) && str4.equals(name)) {
                                                try {
                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                    while (true) {
                                                        try {
                                                            int i5 = zipInputStream.read(bArr);
                                                            if (i5 > 0) {
                                                                byteArrayOutputStream.write(bArr, 0, i5);
                                                            } else {
                                                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                if (byteArray == null) {
                                                                    byteArrayOutputStream.close();
                                                                } else {
                                                                    rUSShelfInfo.m = byteArray;
                                                                    byteArrayOutputStream.close();
                                                                    zipInputStream.close();
                                                                    try {
                                                                        Cursor cursorQuery = context.getContentResolver().query(j5.a, new String[]{"version"}, a9.d("filterName=\"", str3, "\""), null, null);
                                                                        if (cursorQuery != null) {
                                                                            try {
                                                                                if (cursorQuery.moveToFirst()) {
                                                                                    try {
                                                                                        j2 = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex("version")));
                                                                                        break;
                                                                                    } catch (NumberFormatException unused2) {
                                                                                    }
                                                                                    int i6 = j2 < j ? z ? 1 : 0 : 0;
                                                                                    if (i6 == 0) {
                                                                                        rUSShelfInfo.j = 102;
                                                                                    }
                                                                                    i = i6 ^ (z ? 1 : 0);
                                                                                    cursorQuery.close();
                                                                                } else {
                                                                                    rUSShelfInfo.l = z;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    i = 0;
                                                                                }
                                                                            } catch (Throwable th) {
                                                                                if (cursorQuery == null) {
                                                                                    throw th;
                                                                                }
                                                                                try {
                                                                                    cursorQuery.close();
                                                                                    throw th;
                                                                                } catch (Throwable th2) {
                                                                                    th.addSuppressed(th2);
                                                                                    throw th;
                                                                                }
                                                                                nb.a("RUSShelfHelper", "update:" + i);
                                                                                if (z != i) {
                                                                                    if (2 != i) {
                                                                                        z = false;
                                                                                    } else {
                                                                                        strB = eg.b(rUSShelfInfo.m);
                                                                                        nb.a("RUSShelfHelper", "calBufMd5:" + strB + "  md5:" + str2);
                                                                                        if (TextUtils.isEmpty(strB)) {
                                                                                            rUSShelfInfo.j = 201;
                                                                                            z = false;
                                                                                        } else {
                                                                                            rUSShelfInfo.j = 201;
                                                                                            z = false;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                return Boolean.valueOf(z);
                                                                            }
                                                                        } else {
                                                                            rUSShelfInfo.l = z;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            i = 0;
                                                                        }
                                                                    } catch (Exception e) {
                                                                        rUSShelfInfo.j = 204;
                                                                        nb.a("RUSShelfHelper", "compare db version failed:" + e.getMessage());
                                                                        i = 2;
                                                                    }
                                                                    nb.a("RUSShelfHelper", "update:" + i);
                                                                    if (z != i) {
                                                                        if (2 != i) {
                                                                            strB = eg.b(rUSShelfInfo.m);
                                                                            nb.a("RUSShelfHelper", "calBufMd5:" + strB + "  md5:" + str2);
                                                                            if (TextUtils.isEmpty(strB) || !strB.equals(str2)) {
                                                                                rUSShelfInfo.j = 201;
                                                                            } else {
                                                                                try {
                                                                                    ContentValues contentValues = new ContentValues();
                                                                                    contentValues.put("filterName", str3);
                                                                                    contentValues.put("version", rUSShelfInfo.e);
                                                                                    contentValues.put("md5", str2);
                                                                                    byte[] bArr2 = rUSShelfInfo.m;
                                                                                    if ("0".equals(rUSShelfInfo.h)) {
                                                                                        contentValues.put("binary", bArr2);
                                                                                    } else {
                                                                                        contentValues.put("xml", new String(bArr2, StandardCharsets.UTF_8));
                                                                                    }
                                                                                    if (rUSShelfInfo.l) {
                                                                                        contentValues.put("isOpen", "1");
                                                                                        context.getContentResolver().insert(j5.a, contentValues);
                                                                                    } else {
                                                                                        context.getContentResolver().update(j5.a, contentValues, "filterName=?", new String[]{str3});
                                                                                    }
                                                                                    if (g8.c(context, str3, bArr2)) {
                                                                                        NotifyBean notifyBean = (NotifyBean) bcVar.d;
                                                                                        if (!notifyBean.mBusinessCode.contains(str3)) {
                                                                                            notifyBean.mBusinessCode.add(str3);
                                                                                        }
                                                                                        ArrayList arrayList2 = rUSShelfInfo.g;
                                                                                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                                                                                            int size = arrayList2.size();
                                                                                            int i7 = 0;
                                                                                            while (i7 < size) {
                                                                                                int i8 = i7 + 1;
                                                                                                String str5 = (String) arrayList2.get(i7);
                                                                                                if (!TextUtils.isEmpty(str5) && !"default".equals(str5) && !"android".equals(str5) && !notifyBean.mPackageNames.contains(str5)) {
                                                                                                    try {
                                                                                                        Bundle bundle = context.getPackageManager().getApplicationInfo(str5, CpioConstants.C_IWUSR).metaData;
                                                                                                        if (bundle != null) {
                                                                                                            String string = bundle.getString("rus_static_broadcast_biz_list");
                                                                                                            if (!TextUtils.isEmpty(string)) {
                                                                                                                String[] strArrSplit = string.split(",");
                                                                                                                if (strArrSplit.length != 0) {
                                                                                                                    for (String str6 : strArrSplit) {
                                                                                                                        if (str3.equals(str6.trim()) && !notifyBean.mPackageNames.contains(str5)) {
                                                                                                                            notifyBean.mPackageNames.add(str5);
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (Exception e2) {
                                                                                                        nb.a("RUSShelfHelper", "not find:" + e2);
                                                                                                    }
                                                                                                }
                                                                                                i7 = i8;
                                                                                            }
                                                                                        }
                                                                                        rUSShelfInfo.j = 101;
                                                                                    } else {
                                                                                        nb.a("RUSShelfHelper", "database check error, clean it from db");
                                                                                        try {
                                                                                            context.getContentResolver().delete(j5.a, "filterName=?", new String[]{str3});
                                                                                        } catch (Exception unused3) {
                                                                                            nb.a("DatabaseUtils", "delete database item error during deleteDatabaseItem");
                                                                                        }
                                                                                        rUSShelfInfo.j = 203;
                                                                                        nb.a("RUSShelfHelper", "update something error.");
                                                                                    }
                                                                                } catch (Exception e3) {
                                                                                    rUSShelfInfo.j = 202;
                                                                                    nb.b("RUSShelfHelper", "update db failed:" + e3.getMessage());
                                                                                }
                                                                            }
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th3) {
                                                            try {
                                                                byteArrayOutputStream.close();
                                                                throw th3;
                                                            } catch (Throwable th4) {
                                                                th3.addSuppressed(th4);
                                                                throw th3;
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e4) {
                                                    nb.b("RUSShelfHelper", "get sota zip byte error:" + e4.getMessage());
                                                    zipInputStream.closeEntry();
                                                    z = true;
                                                }
                                            }
                                            z = true;
                                        }
                                    }
                                    zipInputStream.close();
                                    nb.a("RUSShelfHelper", "parse rus info content is null.");
                                    rUSShelfInfo.j = 205;
                                }
                            } catch (Throwable th5) {
                                try {
                                    zipInputStream.close();
                                    throw th5;
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                    throw th5;
                                }
                            }
                        } catch (Exception e5) {
                            nb.b("RUSShelfHelper", "get sota zip error:" + e5);
                        }
                    }
                    z = false;
                    break;
                }
                return Boolean.valueOf(z);
        }
    }
}
