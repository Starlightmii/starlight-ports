package com.heytap.nearx.tangramconfig.device;

import com.heytap.nearx.tangramconfig.BuildConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.jvm.internal.j;
import kotlin.text.c;
import kotlin.text.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\u001e\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001\u001a\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0004¨\u0006\f"}, d2 = {"getFolderName", "", "filePath", "makeDirs", "", "readFile", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "charsetName", "writeFile", "content", "append", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class FileUtilKt {
    private static final String getFolderName(String str) {
        if (str.length() == 0) {
            return str;
        }
        String separator = File.separator;
        j.f(separator, "separator");
        int iI0 = o.i0(6, str, separator);
        if (iI0 == -1) {
            return "";
        }
        String strSubstring = str.substring(0, iI0);
        j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    private static final boolean makeDirs(String str) {
        String folderName = getFolderName(str);
        if (folderName.length() == 0) {
            return false;
        }
        File file = new File(folderName);
        return file.exists() || file.mkdirs();
    }

    public static final StringBuilder readFile(String filePath, String charsetName) {
        j.g(filePath, "filePath");
        j.g(charsetName, "charsetName");
        File file = new File(filePath);
        StringBuilder sb2 = new StringBuilder("");
        if (!file.isFile()) {
            return null;
        }
        Charset charsetForName = Charset.forName(charsetName);
        j.f(charsetForName, "forName(charsetName)");
        Iterator it = b.e(file, charsetForName).iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append("\r\n");
        }
        return sb2;
    }

    public static final boolean writeFile(String filePath, String content, boolean z10) {
        j.g(filePath, "filePath");
        j.g(content, "content");
        if (content.length() == 0) {
            return false;
        }
        try {
            makeDirs(filePath);
            File file = new File(filePath);
            if (!file.exists()) {
                file.createNewFile();
            }
            Charset charset = c.f10965a;
            j.g(charset, "charset");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                b.f(fileOutputStream, content, charset);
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
        } catch (IOException unused) {
            return false;
        }
    }
}
