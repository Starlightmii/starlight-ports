package defpackage;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.heytap.mcssdk.constant.b;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class o7 {
    public static final r9 a = new r9(16);
    public static final qd b;
    public static final Object c;
    public static final yd d;
    public static final k7 e;

    static {
        qd qdVar = new qd();
        qdVar.a = new Object();
        nd ndVar = new nd();
        ndVar.a = qdVar;
        VarHandle.storeStoreFence();
        qdVar.d = ndVar;
        qdVar.g = "fonts";
        qdVar.f = 10;
        qdVar.e = 10000;
        VarHandle.storeStoreFence();
        b = qdVar;
        c = new Object();
        d = new yd();
        e = new k7(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static l7 a(Context context, c7 c7Var) throws PackageManager.NameNotFoundException {
        Cursor cursorQuery;
        PackageManager packageManager = context.getPackageManager();
        context.getResources();
        String str = c7Var.a;
        String str2 = c7Var.b;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException("No package found for authority: ".concat(str));
        }
        if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
            throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        k7 k7Var = e;
        Collections.sort(arrayList, k7Var);
        List list = c7Var.d;
        int i = 0;
        loop1: while (true) {
            cursorQuery = null;
            if (i >= list.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
            Collections.sort(arrayList2, k7Var);
            if (arrayList.size() == arrayList2.size()) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break loop1;
                    }
                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                        break;
                    }
                    i2++;
                }
            }
            i++;
        }
        int i3 = 1;
        if (providerInfoResolveContentProvider == null) {
            return new l7(1, null);
        }
        String str3 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme(b.g).authority(str3).build();
        Uri uriBuild2 = new Uri.Builder().scheme(b.g).authority(str3).appendPath("file").build();
        try {
            cursorQuery = context.getContentResolver().query(uriBuild, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{c7Var.c}, null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = cursorQuery.getColumnIndex("_id");
                int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                while (cursorQuery.moveToNext()) {
                    if (columnIndex != -1) {
                        cursorQuery.getInt(columnIndex);
                    }
                    int i4 = columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0;
                    Uri uriWithAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3));
                    int i5 = columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400;
                    boolean z = (columnIndex6 == -1 || cursorQuery.getInt(columnIndex6) != i3) ? 0 : i3;
                    m7 m7Var = new m7();
                    uriWithAppendedId.getClass();
                    m7Var.a = uriWithAppendedId;
                    m7Var.b = i4;
                    m7Var.c = i5;
                    m7Var.d = z;
                    VarHandle.storeStoreFence();
                    arrayList3.add(m7Var);
                    i3 = 1;
                }
            }
            return new l7(0, (m7[]) arrayList3.toArray(new m7[0]));
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public static n7 b(Context context, c7 c7Var, int i) {
        try {
            l7 l7VarA = a(context, c7Var);
            int i2 = l7VarA.a;
            if (i2 != 0) {
                return new n7(null, i2 == 1 ? -2 : -3);
            }
            m7[] m7VarArr = l7VarA.b;
            qf.a.getClass();
            ContentResolver contentResolver = context.getContentResolver();
            FontFamily.Builder builder = null;
            for (m7 m7Var : m7VarArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(m7Var.a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(m7Var.c).setSlant(m7Var.d ? 1 : 0).setTtcIndex(m7Var.b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException unused) {
                }
            }
            Typeface typefaceBuild = builder != null ? new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) == 0 ? 0 : 1)).build() : null;
            return new n7(typefaceBuild, typefaceBuild != null ? 0 : -3);
        } catch (PackageManager.NameNotFoundException unused2) {
            return new n7(null, -1);
        }
    }
}
