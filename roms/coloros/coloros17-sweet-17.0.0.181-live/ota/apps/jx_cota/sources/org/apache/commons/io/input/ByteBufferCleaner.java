package org.apache.commons.io.input;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class ByteBufferCleaner {
    private static final Cleaner INSTANCE = getCleaner();

    public interface Cleaner {
        void clean(ByteBuffer byteBuffer);
    }

    public static final class Java8Cleaner implements Cleaner {
        private final Method cleanMethod;
        private final Method cleanerMethod;

        @Override // org.apache.commons.io.input.ByteBufferCleaner.Cleaner
        public void clean(ByteBuffer byteBuffer) throws IllegalAccessException, InvocationTargetException {
            Object objInvoke = this.cleanerMethod.invoke(byteBuffer, null);
            if (objInvoke != null) {
                this.cleanMethod.invoke(objInvoke, null);
            }
        }

        private Java8Cleaner() {
            this.cleanMethod = Class.forName("sun.misc.Cleaner").getMethod("clean", null);
            this.cleanerMethod = Class.forName("sun.nio.ch.DirectBuffer").getMethod("cleaner", null);
        }
    }

    public static final class Java9Cleaner implements Cleaner {
        private final Method invokeCleaner;
        private final Object theUnsafe;

        @Override // org.apache.commons.io.input.ByteBufferCleaner.Cleaner
        public void clean(ByteBuffer byteBuffer) throws IllegalAccessException, InvocationTargetException {
            this.invokeCleaner.invoke(this.theUnsafe, byteBuffer);
        }

        private Java9Cleaner() throws NoSuchFieldException, ClassNotFoundException {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            this.theUnsafe = declaredField.get(null);
            this.invokeCleaner = cls.getMethod("invokeCleaner", ByteBuffer.class);
        }
    }

    public static void clean(ByteBuffer byteBuffer) {
        try {
            INSTANCE.clean(byteBuffer);
        } catch (Exception e10) {
            throw new IllegalStateException("Failed to clean direct buffer.", e10);
        }
    }

    private static Cleaner getCleaner() {
        try {
            return new Java8Cleaner();
        } catch (Exception e10) {
            try {
                return new Java9Cleaner();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to initialize a Cleaner.", e10);
            }
        }
    }

    public static boolean isSupported() {
        return INSTANCE != null;
    }
}
