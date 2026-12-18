package com.wave.zero.flow.service;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
public final /* synthetic */ class acgpossk implements Function1 {
    public final /* synthetic */ int ffxhxfettt;
    public final /* synthetic */ PlatformAssistDaemon fgxivodr;

    public /* synthetic */ acgpossk(PlatformAssistDaemon platformAssistDaemon, int i) {
        this.ffxhxfettt = i;
        this.fgxivodr = platformAssistDaemon;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.ffxhxfettt) {
            case 0:
                return PlatformAssistDaemon.ccudb.abwuff(this.fgxivodr, (JSONObject) obj);
            case 1:
                return PlatformAssistDaemon.cobonod.adwzbugqk(this.fgxivodr, (JSONObject) obj);
            default:
                return PlatformAssistDaemon.ebvhi.abwuff(this.fgxivodr, ((Boolean) obj).booleanValue());
        }
    }
}
