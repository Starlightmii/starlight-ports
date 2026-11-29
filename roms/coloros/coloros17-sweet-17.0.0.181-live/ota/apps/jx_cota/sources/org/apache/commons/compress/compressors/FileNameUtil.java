package org.apache.commons.compress.compressors;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import n.f;

/* JADX INFO: loaded from: classes.dex */
public class FileNameUtil {
    private final Map<String, String> compressSuffix = new HashMap();
    private final String defaultExtension;
    private final int longestCompressedSuffix;
    private final int longestUncompressedSuffix;
    private final int shortestCompressedSuffix;
    private final int shortestUncompressedSuffix;
    private final Map<String, String> uncompressSuffix;

    public FileNameUtil(Map<String, String> map, String str) {
        this.uncompressSuffix = Collections.unmodifiableMap(map);
        int i7 = Integer.MIN_VALUE;
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MAX_VALUE;
        int i12 = Integer.MIN_VALUE;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            int length = entry.getKey().length();
            i7 = length > i7 ? length : i7;
            i10 = length < i10 ? length : i10;
            String value = entry.getValue();
            int length2 = value.length();
            if (length2 > 0) {
                this.compressSuffix.computeIfAbsent(value, new a(0, entry));
                i12 = length2 > i12 ? length2 : i12;
                if (length2 < i11) {
                    i11 = length2;
                }
            }
        }
        this.longestCompressedSuffix = i7;
        this.longestUncompressedSuffix = i12;
        this.shortestCompressedSuffix = i10;
        this.shortestUncompressedSuffix = i11;
        this.defaultExtension = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$new$0(Map.Entry entry, String str) {
        return (String) entry.getKey();
    }

    public String getCompressedFileName(String str) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i7 = this.shortestUncompressedSuffix; i7 <= this.longestUncompressedSuffix && i7 < length; i7++) {
            int i10 = length - i7;
            String str2 = this.compressSuffix.get(lowerCase.substring(i10));
            if (str2 != null) {
                return str.substring(0, i10) + str2;
            }
        }
        StringBuilder sbA = f.a(str);
        sbA.append(this.defaultExtension);
        return sbA.toString();
    }

    @Deprecated
    public String getCompressedFilename(String str) {
        return getCompressedFileName(str);
    }

    public String getUncompressedFileName(String str) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i7 = this.shortestCompressedSuffix; i7 <= this.longestCompressedSuffix && i7 < length; i7++) {
            int i10 = length - i7;
            String str2 = this.uncompressSuffix.get(lowerCase.substring(i10));
            if (str2 != null) {
                return str.substring(0, i10) + str2;
            }
        }
        return str;
    }

    @Deprecated
    public String getUncompressedFilename(String str) {
        return getUncompressedFileName(str);
    }

    public boolean isCompressedFileName(String str) {
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int length = lowerCase.length();
        for (int i7 = this.shortestCompressedSuffix; i7 <= this.longestCompressedSuffix && i7 < length; i7++) {
            if (this.uncompressSuffix.containsKey(lowerCase.substring(length - i7))) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public boolean isCompressedFilename(String str) {
        return isCompressedFileName(str);
    }
}
