package com.oppo.obus.common.report.core.entity.v32;

import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import com.oppo.obus.common.configmetadata.core.exception.ProtobufSerializationException;
import com.oppo.obus.common.protobuf.ProtobufSerializable;
import io.protostuff.t;
import java.util.List;
import je.c;
import o7.b;

/* JADX INFO: loaded from: classes2.dex */
public class Message implements ProtobufSerializable {
    private static final long serialVersionUID = -467210921755017417L;

    @t(3)
    @b("local_conf")
    private AreaConfig clientConf;

    @t(1)
    @b("common_head")
    private c commonHead;

    @t(2)
    @b("datas")
    private List<je.b> datas;

    public Message() {
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Message;
    }

    public Message copyWithNewDatas(List<je.b> list) {
        return new Message().setDatas(list).setCommonHead(this.commonHead).setClientConf(this.clientConf);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Message)) {
            return false;
        }
        Message message = (Message) obj;
        if (!message.canEqual(this)) {
            return false;
        }
        c commonHead = getCommonHead();
        c commonHead2 = message.getCommonHead();
        if (commonHead != null ? !commonHead.equals(commonHead2) : commonHead2 != null) {
            return false;
        }
        List<je.b> datas = getDatas();
        List<je.b> datas2 = message.getDatas();
        if (datas != null ? !datas.equals(datas2) : datas2 != null) {
            return false;
        }
        AreaConfig clientConf = getClientConf();
        AreaConfig clientConf2 = message.getClientConf();
        return clientConf != null ? clientConf.equals(clientConf2) : clientConf2 == null;
    }

    public AreaConfig getClientConf() {
        return this.clientConf;
    }

    public c getCommonHead() {
        return this.commonHead;
    }

    public List<je.b> getDatas() {
        return this.datas;
    }

    public int hashCode() {
        c commonHead = getCommonHead();
        int iHashCode = commonHead == null ? 43 : commonHead.hashCode();
        List<je.b> datas = getDatas();
        int i9 = (iHashCode + 59) * 59;
        int iHashCode2 = datas == null ? 43 : datas.hashCode();
        AreaConfig clientConf = getClientConf();
        return ((i9 + iHashCode2) * 59) + (clientConf != null ? clientConf.hashCode() : 43);
    }

    public Message setClientConf(AreaConfig areaConfig) {
        this.clientConf = areaConfig;
        return this;
    }

    public Message setCommonHead(c cVar) {
        this.commonHead = cVar;
        return this;
    }

    public Message setDatas(List<je.b> list) {
        this.datas = list;
        return this;
    }

    @Override // com.oppo.obus.common.protobuf.ProtobufSerializable
    public /* bridge */ /* synthetic */ byte[] toPb() throws ProtobufSerializationException {
        return super.toPb();
    }

    public String toString() {
        return "Message(commonHead=" + getCommonHead() + ", datas=" + getDatas() + ", clientConf=" + getClientConf() + ")";
    }

    public Message(c cVar, List<je.b> list, AreaConfig areaConfig) {
        this.commonHead = cVar;
        this.datas = list;
        this.clientConf = areaConfig;
    }
}
