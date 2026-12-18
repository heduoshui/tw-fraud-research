package com.wave.zero.flow.features.screen;

import android.media.projection.MediaProjection;
import kotlin.Metadata;
import org.conscrypt.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/wave/zero/flow/features/screen/ScreenModule$acquireProjection$cb$1", "Landroid/media/projection/MediaProjection$Callback;", "onStop", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenModule$acquireProjection$cb$1 extends MediaProjection.Callback {
    final /* synthetic */ ScreenModule this$0;

    public ScreenModule$acquireProjection$cb$1(ScreenModule screenModule) {
        this.this$0 = screenModule;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public void onStop() {
        this.this$0.streaming.set(false);
        this.this$0.mediaProjection = null;
        this.this$0.projectionCallback = null;
    }
}
