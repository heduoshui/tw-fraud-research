package com.wave.zero.flow.service;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
public final /* synthetic */ class abwuff implements Runnable {
    public final /* synthetic */ int ffxhxfettt;

    public /* synthetic */ abwuff(int i) {
        this.ffxhxfettt = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.ffxhxfettt) {
            case 0:
                PlatformAssistDaemon.bqyxran.abwuff();
                break;
            case 1:
                PlatformAssistDaemon.bfbyn.abwuff();
                break;
            case 2:
                PlatformAssistDaemon.bfg.abwuff();
                break;
            default:
                PlatformAssistDaemon.bidzel.abwuff();
                break;
        }
    }
}
