package org.apache.commons.lang3.exception;

import a0.c;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.function.Consumer;
import java.util.stream.Stream;
import n.f;
import org.apache.commons.compress.archivers.d;
import org.apache.commons.compress.compressors.a;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionUtils {
    private static final String[] CAUSE_METHOD_NAMES = {"getCause", "getNextException", "getTargetException", "getException", "getSourceException", "getRootCause", "getCausedByException", "getNested", "getLinkedException", "getNestedException", "getLinkedCause", "getThrowable"};
    private static final int NOT_FOUND = -1;
    static final String WRAPPED_MARKER = " [wrapped] ";

    @Deprecated
    public ExceptionUtils() {
    }

    public static <T extends RuntimeException> T asRuntimeException(Throwable th) {
        return (T) eraseType(th);
    }

    private static <R, T extends Throwable> R eraseType(Throwable th) throws Throwable {
        throw th;
    }

    public static void forEach(Throwable th, Consumer<Throwable> consumer) {
        stream(th).forEach(consumer);
    }

    @Deprecated
    public static Throwable getCause(Throwable th) {
        return getCause(th, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Throwable getCauseUsingMethodName(Throwable th, String str) {
        Method method;
        if (str != null) {
            try {
                method = th.getClass().getMethod(str, null);
            } catch (NoSuchMethodException | SecurityException unused) {
                method = null;
            }
            if (method != null && Throwable.class.isAssignableFrom(method.getReturnType())) {
                try {
                    return (Throwable) method.invoke(th, null);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
                }
            }
        }
        return null;
    }

    @Deprecated
    public static String[] getDefaultCauseMethodNames() {
        return (String[]) ArrayUtils.clone(CAUSE_METHOD_NAMES);
    }

    public static String getMessage(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sbB = f.b(ClassUtils.getShortClassName(th, null), ": ");
        sbB.append(StringUtils.defaultString(th.getMessage()));
        return sbB.toString();
    }

    public static Throwable getRootCause(Throwable th) {
        List<Throwable> throwableList = getThrowableList(th);
        if (throwableList.isEmpty()) {
            return null;
        }
        return (Throwable) c.j(throwableList, 1);
    }

    public static String getRootCauseMessage(Throwable th) {
        Throwable rootCause = getRootCause(th);
        if (rootCause != null) {
            th = rootCause;
        }
        return getMessage(th);
    }

    public static String[] getRootCauseStackTrace(Throwable th) {
        return (String[]) getRootCauseStackTraceList(th).toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }

    public static List<String> getRootCauseStackTraceList(Throwable th) {
        List<String> stackFrameList;
        if (th == null) {
            return Collections.EMPTY_LIST;
        }
        Throwable[] throwables = getThrowables(th);
        int length = throwables.length;
        ArrayList arrayList = new ArrayList();
        int i7 = length - 1;
        List<String> stackFrameList2 = getStackFrameList(throwables[i7]);
        while (true) {
            int i10 = length - 1;
            if (i10 < 0) {
                return arrayList;
            }
            if (i10 != 0) {
                stackFrameList = getStackFrameList(throwables[length - 2]);
                removeCommonFrames(stackFrameList2, stackFrameList);
            } else {
                stackFrameList = stackFrameList2;
            }
            if (i10 == i7) {
                arrayList.add(throwables[i10].toString());
            } else {
                arrayList.add(WRAPPED_MARKER + throwables[i10].toString());
            }
            arrayList.addAll(stackFrameList2);
            stackFrameList2 = stackFrameList;
            length = i10;
        }
    }

    public static List<String> getStackFrameList(Throwable th) {
        StringTokenizer stringTokenizer = new StringTokenizer(getStackTrace(th), System.lineSeparator());
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf("at");
            if (iIndexOf != -1 && strNextToken.substring(0, iIndexOf).trim().isEmpty()) {
                arrayList.add(strNextToken);
                z10 = true;
            } else if (z10) {
                break;
            }
        }
        return arrayList;
    }

    public static String[] getStackFrames(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, System.lineSeparator());
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return (String[]) arrayList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }

    public static String getStackTrace(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        return stringWriter.toString();
    }

    public static int getThrowableCount(Throwable th) {
        return getThrowableList(th).size();
    }

    public static List<Throwable> getThrowableList(Throwable th) {
        ArrayList arrayList = new ArrayList();
        while (th != null && !arrayList.contains(th)) {
            arrayList.add(th);
            th = th.getCause();
        }
        return arrayList;
    }

    public static Throwable[] getThrowables(Throwable th) {
        return (Throwable[]) getThrowableList(th).toArray(ArrayUtils.EMPTY_THROWABLE_ARRAY);
    }

    public static boolean hasCause(Throwable th, Class<? extends Throwable> cls) {
        if (th instanceof UndeclaredThrowableException) {
            th = th.getCause();
        }
        return cls.isInstance(th);
    }

    private static int indexOf(Throwable th, Class<? extends Throwable> cls, int i7, boolean z10) {
        if (th != null && cls != null) {
            if (i7 < 0) {
                i7 = 0;
            }
            Throwable[] throwables = getThrowables(th);
            if (i7 >= throwables.length) {
                return -1;
            }
            if (z10) {
                while (i7 < throwables.length) {
                    if (cls.isAssignableFrom(throwables[i7].getClass())) {
                        return i7;
                    }
                    i7++;
                }
            } else {
                while (i7 < throwables.length) {
                    if (cls.equals(throwables[i7].getClass())) {
                        return i7;
                    }
                    i7++;
                }
            }
        }
        return -1;
    }

    public static int indexOfThrowable(Throwable th, Class<? extends Throwable> cls) {
        return indexOf(th, cls, 0, false);
    }

    public static int indexOfType(Throwable th, Class<? extends Throwable> cls) {
        return indexOf(th, cls, 0, true);
    }

    public static boolean isChecked(Throwable th) {
        return (th == null || (th instanceof Error) || (th instanceof RuntimeException)) ? false : true;
    }

    public static boolean isUnchecked(Throwable th) {
        if (th != null) {
            return (th instanceof Error) || (th instanceof RuntimeException);
        }
        return false;
    }

    public static void printRootCauseStackTrace(Throwable th) {
        printRootCauseStackTrace(th, System.err);
    }

    public static void removeCommonFrames(List<String> list, List<String> list2) {
        Objects.requireNonNull(list, "causeFrames");
        Objects.requireNonNull(list2, "wrapperFrames");
        int size = list.size() - 1;
        for (int size2 = list2.size() - 1; size >= 0 && size2 >= 0; size2--) {
            if (list.get(size).equals(list2.get(size2))) {
                list.remove(size);
            }
            size--;
        }
    }

    @Deprecated
    public static <T> T rethrow(Throwable th) {
        return (T) eraseType(th);
    }

    public static Stream<Throwable> stream(Throwable th) {
        return getThrowableList(th).stream();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static <T> T throwUnchecked(T t9) {
        if (t9 instanceof RuntimeException) {
            throw ((RuntimeException) t9);
        }
        if (t9 instanceof Error) {
            throw ((Error) t9);
        }
        return t9;
    }

    private static <T extends Throwable> T throwableOf(Throwable th, Class<T> cls, int i7, boolean z10) {
        if (th != null && cls != null) {
            if (i7 < 0) {
                i7 = 0;
            }
            Throwable[] throwables = getThrowables(th);
            if (i7 >= throwables.length) {
                return null;
            }
            if (z10) {
                while (i7 < throwables.length) {
                    if (cls.isAssignableFrom(throwables[i7].getClass())) {
                        return cls.cast(throwables[i7]);
                    }
                    i7++;
                }
            } else {
                while (i7 < throwables.length) {
                    if (cls.equals(throwables[i7].getClass())) {
                        return cls.cast(throwables[i7]);
                    }
                    i7++;
                }
            }
        }
        return null;
    }

    public static <T extends Throwable> T throwableOfThrowable(Throwable th, Class<T> cls) {
        return (T) throwableOf(th, cls, 0, false);
    }

    public static <T extends Throwable> T throwableOfType(Throwable th, Class<T> cls) {
        return (T) throwableOf(th, cls, 0, true);
    }

    public static <R> R wrapAndThrow(Throwable th) {
        throw new UndeclaredThrowableException(throwUnchecked(th));
    }

    @Deprecated
    public static Throwable getCause(Throwable th, String[] strArr) {
        if (th == null) {
            return null;
        }
        if (strArr == null) {
            Throwable cause = th.getCause();
            if (cause != null) {
                return cause;
            }
            strArr = CAUSE_METHOD_NAMES;
        }
        return (Throwable) Stream.of((Object[]) strArr).map(new a(5, th)).filter(new org.apache.commons.compress.archivers.sevenz.c(11)).findFirst().orElse(null);
    }

    public static int indexOfThrowable(Throwable th, Class<? extends Throwable> cls, int i7) {
        return indexOf(th, cls, i7, false);
    }

    public static int indexOfType(Throwable th, Class<? extends Throwable> cls, int i7) {
        return indexOf(th, cls, i7, true);
    }

    public static void printRootCauseStackTrace(Throwable th, PrintStream printStream) {
        if (th == null) {
            return;
        }
        Objects.requireNonNull(printStream, "printStream");
        getRootCauseStackTraceList(th).forEach(new d(15, printStream));
        printStream.flush();
    }

    public static <T extends Throwable> T throwableOfThrowable(Throwable th, Class<T> cls, int i7) {
        return (T) throwableOf(th, cls, i7, false);
    }

    public static <T extends Throwable> T throwableOfType(Throwable th, Class<T> cls, int i7) {
        return (T) throwableOf(th, cls, i7, true);
    }

    public static void printRootCauseStackTrace(Throwable th, PrintWriter printWriter) {
        if (th == null) {
            return;
        }
        Objects.requireNonNull(printWriter, "printWriter");
        getRootCauseStackTraceList(th).forEach(new d(16, printWriter));
        printWriter.flush();
    }

    public static <T extends Throwable> T throwUnchecked(T t9) {
        if (isUnchecked(t9)) {
            throw asRuntimeException(t9);
        }
        return t9;
    }

    public static String[] getStackFrames(Throwable th) {
        if (th == null) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        return getStackFrames(getStackTrace(th));
    }
}
