package com.heytap.nearx.tangramconfig.util;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.view.e;
import com.heytap.mspsdk.log.MspLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class FileUtils {
    private static final String TAG = "FileUtils";

    private FileUtils() {
    }

    public static File copyFile(Context context, Uri uri, File file) throws IOException {
        Log.d(TAG, "copyFile:" + uri + " to " + file);
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (!file.exists()) {
            file.createNewFile();
        }
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                    while (true) {
                        int i9 = inputStreamOpenInputStream.read(bArr);
                        if (i9 == -1) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            return file;
                        }
                        fileOutputStream.write(bArr, 0, i9);
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e3) {
                throw e3;
            }
        } catch (Throwable th3) {
            inputStreamOpenInputStream.close();
            throw th3;
        }
    }

    public static void createDirs(String str) {
        MspLog.d(TAG, "createDirs:" + str);
        String[] strArrSplit = str.split("/");
        if (strArrSplit == null || strArrSplit.length == 0) {
            return;
        }
        String strP = "";
        for (String str2 : strArrSplit) {
            strP = e.p(e.s(strP), str2, "/");
            File file = new File(strP);
            if (!file.exists()) {
                file.mkdir();
            }
        }
        MspLog.d(TAG, "str:" + strP);
    }

    public static long getFileSize(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    public static long getFileSize(File file) {
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }
}
