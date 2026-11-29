package com.heytap.nearx.tangramconfig.datasource;

import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/ConfigKeysList;", "", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "controller", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;)V", "", "tag", "Lkotlin/n;", "print", "(Ljava/lang/Object;Ljava/lang/String;)V", "", "keys", "filterConfigKey", "(Ljava/util/List;)Ljava/util/List;", "clearConfigKey", "(Ljava/util/List;)V", "filterTimeout", "()V", "", "INTERVAL_TIMEOUT", "I", "", "Lcom/heytap/nearx/tangramconfig/datasource/ConfigKeys;", "configKeyLists", "Ljava/util/List;", "Lcom/heytap/common/Logger;", "logger", "Lcom/heytap/common/Logger;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConfigKeysList {
    private final int INTERVAL_TIMEOUT;
    private final List<ConfigKeys> configKeyLists;
    private final Logger logger;

    public ConfigKeysList(TangramConfigCtrl controller) {
        j.g(controller, "controller");
        this.INTERVAL_TIMEOUT = 5000;
        this.configKeyLists = new CopyOnWriteArrayList();
        this.logger = controller.getLogger();
    }

    private final void print(Object obj, String str) {
        Logger.d$default(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void print$default(ConfigKeysList configKeysList, Object obj, String str, int i9, Object obj2) {
        if ((i9 & 1) != 0) {
            str = "DataSource";
        }
        configKeysList.print(obj, str);
    }

    public final void clearConfigKey(List<String> keys) {
        j.g(keys, "keys");
        List<ConfigKeys> list = this.configKeyLists;
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.addAll(keys);
            for (ConfigKeys configKeys : this.configKeyLists) {
                if (configKeys.equalList(copyOnWriteArrayList)) {
                    print$default(this, "清除 " + keys + " 任务", null, 1, null);
                    this.configKeyLists.remove(configKeys);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final synchronized List<String> filterConfigKey(List<String> keys) {
        j.g(keys, "keys");
        if (keys.isEmpty()) {
            return null;
        }
        try {
            print$default(this, "开始过滤 " + keys + " 信息", null, 1, null);
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = keys.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                if (!(str == null || str.length() == 0)) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                copyOnWriteArrayList.add((String) it2.next());
            }
            if (this.configKeyLists.size() > 0) {
                Iterator<ConfigKeys> it3 = this.configKeyLists.iterator();
                while (it3.hasNext()) {
                    if (it3.next().equalList(copyOnWriteArrayList)) {
                        print$default(this, "已经存在 " + keys + " 任务", null, 1, null);
                        return null;
                    }
                }
                print$default(this, "新增加筛选 " + copyOnWriteArrayList + " 任务", null, 1, null);
                return n.K0(copyOnWriteArrayList);
            }
            this.configKeyLists.add(new ConfigKeys(copyOnWriteArrayList));
            print$default(this, "新增加 " + keys + " 任务", null, 1, null);
            filterTimeout();
            CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : keys) {
                String str2 = (String) obj;
                if (!(str2 == null || str2.length() == 0)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                copyOnWriteArrayList2.add((String) it4.next());
            }
            print$default(this, "新增加过滤 " + n.K0(copyOnWriteArrayList2) + " 任务", null, 1, null);
            return n.K0(copyOnWriteArrayList2);
        } catch (Throwable th) {
            print$default(this, "未处理 " + th + " 任务", null, 1, null);
            print$default(this, "未处理 " + keys + " 任务", null, 1, null);
            return keys;
        }
    }

    public final void filterTimeout() {
        List<ConfigKeys> list = this.configKeyLists;
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            for (ConfigKeys configKeys : this.configKeyLists) {
                if (System.currentTimeMillis() - configKeys.getStartTime() > this.INTERVAL_TIMEOUT) {
                    print$default(this, "清除超时 " + configKeys + " 任务", null, 1, null);
                    this.configKeyLists.remove(configKeys);
                }
            }
        } catch (Exception unused) {
        }
    }
}
