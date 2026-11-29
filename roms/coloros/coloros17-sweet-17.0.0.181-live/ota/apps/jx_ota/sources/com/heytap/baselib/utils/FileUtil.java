package com.heytap.baselib.utils;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Lcom/heytap/baselib/utils/FileUtil;", "", "()V", "readFile", "", "context", "Landroid/content/Context;", "fileName", "", "saveFile", "", "fileData", "lib_utils_release"}, k = 1, mv = {1, 1, 15})
public final class FileUtil {
    public static final FileUtil INSTANCE = new FileUtil();

    private FileUtil() {
    }

    public final byte[] readFile(Context context, String fileName) {
        j.h(context, "context");
        j.h(fileName, "fileName");
        try {
            StringBuilder sb2 = new StringBuilder();
            File filesDir = context.getFilesDir();
            j.c(filesDir, "context.filesDir");
            sb2.append(filesDir.getAbsolutePath());
            sb2.append(File.separator);
            sb2.append(fileName);
            File file = new File(sb2.toString());
            if (file.exists()) {
                return b.c(file);
            }
            return null;
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return null;
        }
    }

    public final boolean saveFile(Context context, String fileName, byte[] fileData) {
        j.h(context, "context");
        j.h(fileName, "fileName");
        j.h(fileData, "fileData");
        try {
            StringBuilder sb2 = new StringBuilder();
            File filesDir = context.getFilesDir();
            j.c(filesDir, "context.filesDir");
            sb2.append(filesDir.getAbsolutePath());
            sb2.append(File.separator);
            sb2.append(fileName);
            File file = new File(sb2.toString());
            if (file.exists()) {
                if (!file.delete()) {
                    return false;
                }
            } else if (!file.createNewFile()) {
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(fileData);
                b.a(fileOutputStream, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e3) {
            TLog.w$default(TLog.INSTANCE, null, null, e3, 3, null);
            return false;
        }
    }
}
