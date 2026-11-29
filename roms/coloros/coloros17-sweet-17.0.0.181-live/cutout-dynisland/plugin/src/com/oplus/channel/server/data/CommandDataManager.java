package com.oplus.channel.server.data;

import android.os.Bundle;
import android.os.Parcel;
import com.oplus.channel.server.utils.Constants;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.systemui.plugins.r8.C6;
import com.oplus.systemui.plugins.r8.J6;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CommandDataManager {
    private static final String TAG = "CommandDataManager";
    public static final CommandDataManager INSTANCE = new CommandDataManager();
    private static final Map<String, CacheCommandData> commandData = new LinkedHashMap();

    private CommandDataManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle encodeCommandData(List<Command> list) {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
        try {
            parcelObtain.writeInt(1);
            parcelObtain.writeInt(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                parcelObtain.writeInt(1);
                parcelObtain.writeInt(list.get(i).getMethodType());
                parcelObtain.writeInt(2);
                parcelObtain.writeString(list.get(i).getCallbackId());
                parcelObtain.writeInt(3);
                byte[] params = list.get(i).getParams();
                if (params == null) {
                    params = new byte[0];
                }
                parcelObtain.writeInt(params.length);
                parcelObtain.writeByteArray(params);
                parcelObtain.writeInt(100);
            }
            parcelObtain.setDataPosition(0);
            byte[] bArrMarshall = parcelObtain.marshall();
            Bundle bundle = new Bundle();
            bundle.putByteArray(Constants.RESULT_COMMAND_LIST, bArrMarshall);
            return bundle;
        } catch (Exception e) {
            LogUtil.e(TAG, Intrinsics.stringPlus("encodeCommandData Exception : ", e.getMessage()));
            return new Bundle();
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: removeObserveCachedCommandData$lambda-8$lambda-7$lambda-6, reason: not valid java name */
    public static final boolean m8removeObserveCachedCommandData$lambda8$lambda7$lambda6(String observeStr, Command it) {
        Intrinsics.checkNotNullParameter(observeStr, "$observeStr");
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getCallbackId(), observeStr)) {
            return it.getMethodType() == 2 || it.getMethodType() == 3;
        }
        return false;
    }

    public final void cacheCommandData(String clientName, List<Command> commandList) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(commandList, "commandList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : commandList) {
            Command command = (Command) obj;
            if (command.getMethodType() == 2 || command.getMethodType() == 3) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : commandList) {
            Command command2 = (Command) obj2;
            if (command2.getMethodType() != 2 && command2.getMethodType() != 3) {
                arrayList2.add(obj2);
            }
        }
        Map<String, CacheCommandData> map = commandData;
        synchronized (map) {
            try {
                CacheCommandData cacheCommandData = map.get(clientName);
                if (cacheCommandData == null) {
                    cacheCommandData = null;
                } else {
                    cacheCommandData.setObserverList(TypeIntrinsics.asMutableList(arrayList));
                    J6.Y(cacheCommandData.getPendingCommandList(), arrayList2);
                }
                if (cacheCommandData == null) {
                    cacheCommandData = new CacheCommandData(TypeIntrinsics.asMutableList(arrayList), new ArrayList(), TypeIntrinsics.asMutableList(arrayList2), null, 8, null);
                }
                map.put(clientName, cacheCommandData);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final CacheCommandData queryCacheCommandData(String clientName) {
        CacheCommandData cacheCommandData;
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Map<String, CacheCommandData> map = commandData;
        synchronized (map) {
            cacheCommandData = map.get(clientName);
        }
        return cacheCommandData;
    }

    public final void removeCachedCommandData(String clientName, Object obj) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Map<String, CacheCommandData> map = commandData;
        synchronized (map) {
            LogUtil.d(TAG, "removeCachedCommandData, businessTag=" + obj + " clientName=" + clientName);
            CacheCommandData cacheCommandData = map.get(clientName);
            if (cacheCommandData != null) {
                cacheCommandData.getCommandList().clear();
            }
        }
    }

    public final void removeObserveCachedCommandData(String clientName, String observeStr) {
        Intrinsics.checkNotNullParameter(clientName, "clientName");
        Intrinsics.checkNotNullParameter(observeStr, "observeStr");
        Map<String, CacheCommandData> map = commandData;
        synchronized (map) {
            StringBuilder sb = new StringBuilder("removeAllCachedCommandData, clientName=");
            sb.append(clientName);
            sb.append(" , commandData=");
            CacheCommandData cacheCommandData = map.get(clientName);
            sb.append(cacheCommandData == null ? null : cacheCommandData.getObserverList());
            LogUtil.d(TAG, sb.toString());
            CacheCommandData cacheCommandData2 = map.get(clientName);
            if (cacheCommandData2 != null) {
                cacheCommandData2.getObserverList().removeIf(new C6(observeStr, 3));
            }
        }
    }

    public static final class CacheCommandData {
        private final List<Command> commandList;
        private final ReentrantLock lock;
        private List<Command> observerList;
        private final List<Command> pendingCommandList;

        public CacheCommandData(List<Command> observerList, List<Command> commandList, List<Command> pendingCommandList, ReentrantLock lock) {
            Intrinsics.checkNotNullParameter(observerList, "observerList");
            Intrinsics.checkNotNullParameter(commandList, "commandList");
            Intrinsics.checkNotNullParameter(pendingCommandList, "pendingCommandList");
            Intrinsics.checkNotNullParameter(lock, "lock");
            this.observerList = observerList;
            this.commandList = commandList;
            this.pendingCommandList = pendingCommandList;
            this.lock = lock;
        }

        public final void acquireLock() {
            this.lock.lock();
        }

        public final Bundle encodeCacheCommandData(String clientName, Object obj) {
            Intrinsics.checkNotNullParameter(clientName, "clientName");
            EmptyList emptyList = EmptyList.b;
            synchronized (CommandDataManager.commandData) {
                CacheCommandData cacheCommandData = (CacheCommandData) CommandDataManager.commandData.get(clientName);
                if (cacheCommandData == null) {
                    LogUtil.d(CommandDataManager.TAG, "encodeCacheCommandData, businessTag=" + obj + " clientName=" + clientName + ", pullCommand=" + emptyList);
                    return new Bundle();
                }
                cacheCommandData.getCommandList().addAll(cacheCommandData.getPendingCommandList());
                cacheCommandData.getPendingCommandList().clear();
                ArrayList arrayListL0 = L6.l0(cacheCommandData.getObserverList(), cacheCommandData.getCommandList());
                LogUtil.d(CommandDataManager.TAG, "encodeCacheCommandData, businessTag=" + obj + " clientName=" + clientName + ", pullCommand=" + arrayListL0);
                return CommandDataManager.INSTANCE.encodeCommandData(arrayListL0);
            }
        }

        public final List<Command> getCommandList() {
            return this.commandList;
        }

        public final List<Command> getObserverList() {
            return this.observerList;
        }

        public final List<Command> getPendingCommandList() {
            return this.pendingCommandList;
        }

        public final void releaseLock() {
            this.lock.unlock();
        }

        public final void setObserverList(List<Command> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.observerList = list;
        }

        public /* synthetic */ CacheCommandData(List list, List list2, List list3, ReentrantLock reentrantLock, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, list2, list3, (i & 8) != 0 ? new ReentrantLock(true) : reentrantLock);
        }
    }
}
