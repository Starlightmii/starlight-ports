package b2;

import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Method;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.SystemProperties;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2440a;

    static {
        String property = System.getProperty(SystemProperties.JAVA_VM_NAME);
        boolean z10 = false;
        if (property != null) {
            String lowerCase = property.toLowerCase();
            if (lowerCase.contains("dalvik") || lowerCase.contains("lemur")) {
                z10 = true;
            }
        }
        f2440a = z10;
    }

    public static boolean a(String str) {
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt < 1 || cCharAt > 127 || cCharAt == '.') {
                return false;
            }
        }
        return true;
    }

    public static String b(Class cls) {
        if (cls.isPrimitive()) {
            return d(cls);
        }
        if (cls.isArray()) {
            return "[" + b(cls.getComponentType());
        }
        return "L" + f(cls) + ";";
    }

    public static String c(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        StringBuilder sb = new StringBuilder((parameterTypes.length + 1) << 4);
        sb.append('(');
        for (Class<?> cls : parameterTypes) {
            sb.append(b(cls));
        }
        sb.append(')');
        sb.append(b(method.getReturnType()));
        return sb.toString();
    }

    public static String d(Class cls) {
        if (Integer.TYPE == cls) {
            return "I";
        }
        if (Void.TYPE == cls) {
            return "V";
        }
        if (Boolean.TYPE == cls) {
            return "Z";
        }
        if (Character.TYPE == cls) {
            return "C";
        }
        if (Byte.TYPE == cls) {
            return "B";
        }
        if (Short.TYPE == cls) {
            return "S";
        }
        if (Float.TYPE == cls) {
            return "F";
        }
        if (Long.TYPE == cls) {
            return "J";
        }
        if (Double.TYPE == cls) {
            return "D";
        }
        throw new IllegalStateException("Type: " + cls.getCanonicalName() + " is not a primitive type");
    }

    public static String[] e(Executable executable) {
        Class<?>[] parameterTypes;
        Class<?> declaringClass;
        Annotation[][] annotationArrJ;
        String name;
        String strName;
        if (f2440a) {
            return new String[0];
        }
        if (executable instanceof Method) {
            Method method = (Method) executable;
            parameterTypes = method.getParameterTypes();
            name = method.getName();
            declaringClass = method.getDeclaringClass();
            annotationArrJ = q.K(method);
        } else {
            Constructor constructor = (Constructor) executable;
            parameterTypes = constructor.getParameterTypes();
            declaringClass = constructor.getDeclaringClass();
            annotationArrJ = q.J(constructor);
            name = "<init>";
        }
        if (parameterTypes.length == 0) {
            return new String[0];
        }
        ClassLoader classLoader = declaringClass.getClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(declaringClass.getName().replace('.', IOUtils.DIR_SEPARATOR_UNIX) + ".class");
        if (resourceAsStream == null) {
            return new String[0];
        }
        try {
            e9.b bVar = new e9.b(resourceAsStream);
            u1.g gVar = new u1.g(name, parameterTypes);
            bVar.a(gVar);
            String[] strArrA = gVar.a();
            for (int i7 = 0; i7 < strArrA.length; i7++) {
                Annotation[] annotationArr = annotationArrJ[i7];
                if (annotationArr != null) {
                    for (Annotation annotation : annotationArr) {
                        if ((annotation instanceof t1.b) && (strName = ((t1.b) annotation).name()) != null && strName.length() > 0) {
                            strArrA[i7] = strName;
                        }
                    }
                }
            }
            return strArrA;
        } catch (IOException unused) {
            return new String[0];
        } finally {
            g.a(resourceAsStream);
        }
    }

    public static String f(Class cls) {
        if (!cls.isArray()) {
            return !cls.isPrimitive() ? cls.getName().replace('.', IOUtils.DIR_SEPARATOR_UNIX) : d(cls);
        }
        return "[" + b(cls.getComponentType());
    }
}
