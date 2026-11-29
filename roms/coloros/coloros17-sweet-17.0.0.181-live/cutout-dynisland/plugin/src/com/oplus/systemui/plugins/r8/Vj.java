package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.room.RoomDatabase$JournalMode;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class Vj {
    private static final String DB_IMPL_SUFFIX = "_Impl";
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;
    private J2 mAutoCloser;

    @Deprecated
    protected List<Object> mCallbacks;

    @Deprecated
    protected volatile InterfaceC0048an mDatabase;
    private InterfaceC0076bn mOpenHelper;
    private Executor mQueryExecutor;
    private Executor mTransactionExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    private final Map<String, Object> mBackingFieldMap = Collections.synchronizedMap(new HashMap());
    private final Uc mInvalidationTracker = createInvalidationTracker();
    private final Map<Class<?>, Object> mTypeConverters = new HashMap();
    protected Map<Class<Object>, Object> mAutoMigrationSpecs = new HashMap();

    public static Object a(Class cls, InterfaceC0076bn interfaceC0076bn) {
        if (cls.isInstance(interfaceC0076bn)) {
            return interfaceC0076bn;
        }
        if (interfaceC0076bn instanceof H8) {
            return a(cls, ((H8) interfaceC0076bn).getDelegate());
        }
        return null;
    }

    public void assertNotMainThread() {
        if (!this.mAllowMainThreadQueries && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.mSuspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        assertNotMainThread();
        InterfaceC0048an interfaceC0048anX = this.mOpenHelper.x();
        this.mInvalidationTracker.d(interfaceC0048anX);
        if (interfaceC0048anX.r()) {
            interfaceC0048anX.u();
        } else {
            interfaceC0048anX.d();
        }
    }

    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCloseLock.writeLock();
            writeLock.lock();
            try {
                this.mInvalidationTracker.getClass();
                this.mOpenHelper.close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public InterfaceC0159en compileStatement(String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.mOpenHelper.x().l(str);
    }

    public abstract Uc createInvalidationTracker();

    public abstract InterfaceC0076bn createOpenHelper(C0395n8 c0395n8);

    @Deprecated
    public void endTransaction() {
        this.mOpenHelper.x().c();
        if (inTransaction()) {
            return;
        }
        Uc uc = this.mInvalidationTracker;
        if (uc.e.compareAndSet(false, true)) {
            uc.d.getQueryExecutor().execute(uc.k);
        }
    }

    public List<Eg> getAutoMigrations(Map<Class<Object>, Object> map) {
        return Collections.EMPTY_LIST;
    }

    public Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    public Lock getCloseLock() {
        return this.mCloseLock.readLock();
    }

    public Uc getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    public InterfaceC0076bn getOpenHelper() {
        return this.mOpenHelper;
    }

    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return Collections.EMPTY_SET;
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return Collections.EMPTY_MAP;
    }

    public ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    public <T> T getTypeConverter(Class<T> cls) {
        return (T) this.mTypeConverters.get(cls);
    }

    public boolean inTransaction() {
        return this.mOpenHelper.x().o();
    }

    public void init(C0395n8 c0395n8) {
        List list;
        this.mOpenHelper = createOpenHelper(c0395n8);
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        Iterator<Class<Object>> it = requiredAutoMigrationSpecs.iterator();
        while (true) {
            int i = -1;
            if (it.hasNext()) {
                Class<Object> next = it.next();
                int size = c0395n8.d.size() - 1;
                while (true) {
                    list = c0395n8.d;
                    if (size < 0) {
                        break;
                    }
                    if (next.isAssignableFrom(list.get(size).getClass())) {
                        bitSet.set(size);
                        i = size;
                        break;
                    }
                    size--;
                }
                if (i < 0) {
                    throw new IllegalArgumentException("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.");
                }
                Map<Class<Object>, Object> map = this.mAutoMigrationSpecs;
                if (list.get(i) != null) {
                    throw new ClassCastException();
                }
                map.put(next, null);
            } else {
                for (int size2 = c0395n8.d.size() - 1; size2 >= 0; size2--) {
                    if (!bitSet.get(size2)) {
                        throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                    }
                }
                for (Eg eg : getAutoMigrations(this.mAutoMigrationSpecs)) {
                    Wg wg = c0395n8.b;
                    if (!Collections.unmodifiableMap((HashMap) wg.c).containsKey(Integer.valueOf(eg.a))) {
                        wg.h(eg);
                    }
                }
                boolean z = c0395n8.e == RoomDatabase$JournalMode.c;
                this.mOpenHelper.setWriteAheadLoggingEnabled(z);
                this.mCallbacks = null;
                this.mQueryExecutor = C0417o2.f;
                this.mTransactionExecutor = new ExecutorC0216go();
                this.mAllowMainThreadQueries = false;
                this.mWriteAheadLoggingEnabled = z;
                Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
                BitSet bitSet2 = new BitSet();
                Iterator<Map.Entry<Class<?>, List<Class<?>>>> it2 = requiredTypeConverters.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    List list2 = c0395n8.c;
                    if (!zHasNext) {
                        for (int size3 = list2.size() - 1; size3 >= 0; size3--) {
                            if (!bitSet2.get(size3)) {
                                throw new IllegalArgumentException("Unexpected type converter " + list2.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                        }
                        return;
                    }
                    Map.Entry<Class<?>, List<Class<?>>> next2 = it2.next();
                    Class<?> key = next2.getKey();
                    for (Class<?> cls : next2.getValue()) {
                        int size4 = list2.size() - 1;
                        while (true) {
                            if (size4 < 0) {
                                size4 = -1;
                                break;
                            } else {
                                if (cls.isAssignableFrom(list2.get(size4).getClass())) {
                                    bitSet2.set(size4);
                                    break;
                                }
                                size4--;
                            }
                        }
                        if (size4 < 0) {
                            throw new IllegalArgumentException("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                        }
                        this.mTypeConverters.put(cls, list2.get(size4));
                    }
                }
            }
        }
    }

    public void internalInitInvalidationTracker(InterfaceC0048an interfaceC0048an) {
        Uc uc = this.mInvalidationTracker;
        synchronized (uc) {
            try {
                if (uc.f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                interfaceC0048an.g("PRAGMA temp_store = MEMORY;");
                interfaceC0048an.g("PRAGMA recursive_triggers='ON';");
                interfaceC0048an.g("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                uc.d(interfaceC0048an);
                uc.g = interfaceC0048an.l("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                uc.f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isOpen() {
        InterfaceC0048an interfaceC0048an = this.mDatabase;
        return interfaceC0048an != null && interfaceC0048an.isOpen();
    }

    public Cursor query(String str, Object[] objArr) {
        return this.mOpenHelper.x().e(new C0667x1(23, str, objArr));
    }

    public void runInTransaction(Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Deprecated
    public void setTransactionSuccessful() {
        this.mOpenHelper.x().t();
    }

    public Cursor query(InterfaceC0132dn interfaceC0132dn) {
        return query(interfaceC0132dn, (CancellationSignal) null);
    }

    public Cursor query(InterfaceC0132dn interfaceC0132dn, CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return this.mOpenHelper.x().w(interfaceC0132dn, cancellationSignal);
        }
        return this.mOpenHelper.x().e(interfaceC0132dn);
    }

    public <V> V runInTransaction(Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V vCall = callable.call();
                setTransactionSuccessful();
                endTransaction();
                return vCall;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw e2;
            }
        } catch (Throwable th) {
            endTransaction();
            throw th;
        }
    }
}
