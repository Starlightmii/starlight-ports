package org.apache.commons.compress.archivers.zip;

import java.lang.reflect.Method;
import java.nio.file.spi.FileSystemProvider;
import java.util.Locale;
import java.util.function.Predicate;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOCase;
import org.apache.commons.io.file.spi.FileSystemProviders;
import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.exception.DefaultExceptionContext;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7632b;

    public /* synthetic */ d(String str, int i7) {
        this.f7631a = i7;
        this.f7632b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i7 = this.f7631a;
        String str = this.f7632b;
        switch (i7) {
            case 0:
                return ZipEncodingHelper.lambda$isUTF8Alias$0(str, (String) obj);
            case 1:
                return str.equals((String) obj);
            case 2:
                return IOCase.lambda$forName$0(str, (IOCase) obj);
            case 3:
                return FileSystemProviders.lambda$getFileSystemProvider$0(str, (FileSystemProvider) obj);
            case 4:
                return FilenameUtils.wildcardMatch(str, (String) obj);
            case 5:
                return LocaleUtils.lambda$languagesByCountry$2(str, (Locale) obj);
            case 6:
                return LocaleUtils.lambda$countriesByLanguage$0(str, (Locale) obj);
            case 7:
                return DefaultExceptionContext.lambda$getContextValues$0(str, (Pair) obj);
            case 8:
                return DefaultExceptionContext.lambda$setContextValue$2(str, (Pair) obj);
            case 9:
                return DefaultExceptionContext.lambda$getFirstContextValue$1(str, (Pair) obj);
            case 10:
                return MethodUtils.lambda$getMatchingMethod$1(str, (Method) obj);
            default:
                return MethodUtils.lambda$getMatchingMethod$2(str, (Method) obj);
        }
    }
}
