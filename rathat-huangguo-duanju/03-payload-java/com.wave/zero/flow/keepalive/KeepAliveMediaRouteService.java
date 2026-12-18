package com.wave.zero.flow.keepalive;

import android.content.Context;
import android.content.Intent;
import androidx.mediarouter.media.MediaRouteProviderService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.AbstractC0400he;
import z.I9;
import z.dgfqxwcseg;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u0011"}, d2 = {"Lcom/wave/zero/flow/keepalive/KeepAliveMediaRouteService;", "Landroidx/mediarouter/media/MediaRouteProviderService;", "<init>", "()V", BuildConfig.FLAVOR, "aitdjevuve", "onCreate", "Lz/he;", "afsjusblk", "()Lz/he;", "Landroid/content/Intent;", "rootIntent", "onTaskRemoved", "(Landroid/content/Intent;)V", "onDestroy", "gb", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KeepAliveMediaRouteService extends MediaRouteProviderService {
    private static final String gbvwwj = "MediaRouteKeepAlive";

    private final void aitdjevuve() {
        if (dgfqxwcseg.aatfw.aatfw()) {
            return;
        }
        acgpossk acgposskVar = acgpossk.aatfw;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        acgposskVar.abwuff(applicationContext);
    }

    @Override // androidx.mediarouter.media.MediaRouteProviderService
    public AbstractC0400he afsjusblk() {
        return new I9(this);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        aitdjevuve();
    }

    @Override // androidx.mediarouter.media.MediaRouteProviderService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        adwzbugqk adwzbugqkVar = adwzbugqk.aatfw;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        adwzbugqkVar.aatfw(applicationContext, gbvwwj, "服务销毁");
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        adwzbugqk adwzbugqkVar = adwzbugqk.aatfw;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        adwzbugqkVar.aatfw(applicationContext, gbvwwj, "用户划掉任务卡片");
        super.onTaskRemoved(rootIntent);
    }
}
