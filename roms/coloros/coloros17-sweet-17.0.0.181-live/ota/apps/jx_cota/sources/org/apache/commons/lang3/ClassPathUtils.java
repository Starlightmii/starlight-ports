package org.apache.commons.lang3;

import java.util.Objects;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class ClassPathUtils {
    public static String packageToPath(String str) {
        Objects.requireNonNull(str, "path");
        return str.replace('.', IOUtils.DIR_SEPARATOR_UNIX);
    }

    public static String pathToPackage(String str) {
        Objects.requireNonNull(str, "path");
        return str.replace(IOUtils.DIR_SEPARATOR_UNIX, '.');
    }

    public static String toFullyQualifiedName(Class<?> cls, String str) {
        Objects.requireNonNull(cls, "context");
        Objects.requireNonNull(str, "resourceName");
        return toFullyQualifiedName(cls.getPackage(), str);
    }

    public static String toFullyQualifiedPath(Class<?> cls, String str) {
        Objects.requireNonNull(cls, "context");
        Objects.requireNonNull(str, "resourceName");
        return toFullyQualifiedPath(cls.getPackage(), str);
    }

    public static String toFullyQualifiedName(Package r5, String str) {
        Objects.requireNonNull(r5, "context");
        Objects.requireNonNull(str, "resourceName");
        return r5.getName() + "." + str;
    }

    public static String toFullyQualifiedPath(Package r5, String str) {
        Objects.requireNonNull(r5, "context");
        Objects.requireNonNull(str, "resourceName");
        return packageToPath(r5.getName()) + "/" + str;
    }
}
