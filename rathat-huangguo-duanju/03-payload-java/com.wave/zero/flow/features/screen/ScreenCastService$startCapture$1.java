package com.wave.zero.flow.features.screen;

import android.media.projection.MediaProjection;
import android.os.Handler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.conscrypt.BuildConfig;
import z.Hb;
import z.RunnableC0803so;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/wave/zero/flow/features/screen/ScreenCastService$startCapture$1", "Landroid/media/projection/MediaProjection$Callback;", "onStop", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenCastService$startCapture$1 extends MediaProjection.Callback {
    final /* synthetic */ ScreenCastService this$0;

    public ScreenCastService$startCapture$1(ScreenCastService screenCastService) {
        this.this$0 = screenCastService;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public void onStop() {
        Function0<Unit> function0Afiwz;
        Hb.aatfw.afsjusblk("投屏服务", "投屏被系统停止了");
        boolean z2 = this.this$0.suppressProjectionStopCallback;
        this.this$0.suppressProjectionStopCallback = false;
        ScreenCastService.grcptdj = false;
        Handler handler = this.this$0.handler;
        if (handler != null) {
            handler.post(new RunnableC0803so(this.this$0, 2));
        }
        if (z2 || (function0Afiwz = ScreenCastService.INSTANCE.afiwz()) == null) {
            return;
        }
        function0Afiwz.invoke();
    }
}
