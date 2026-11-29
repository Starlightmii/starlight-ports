package org.apache.commons.compress.utils;

import defpackage.a7;
import java.io.File;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class FileNameUtils {
    public static String getBaseName(Path path) {
        Path fileName;
        if (path == null || (fileName = path.getFileName()) == null) {
            return null;
        }
        return a7.b(fileName.toString());
    }

    public static String getExtension(Path path) {
        Path fileName;
        if (path == null || (fileName = path.getFileName()) == null) {
            return null;
        }
        String string = fileName.toString();
        if (string == null) {
            char c = a7.a;
            return null;
        }
        int iA = a7.a(string);
        return iA == -1 ? "" : string.substring(iA + 1);
    }

    @Deprecated
    public static String getBaseName(String str) {
        if (str == null) {
            return null;
        }
        return a7.b(new File(str).getName());
    }

    @Deprecated
    public static String getExtension(String str) {
        if (str == null) {
            char c = a7.a;
            return null;
        }
        int iA = a7.a(str);
        if (iA == -1) {
            return "";
        }
        return str.substring(iA + 1);
    }
}
