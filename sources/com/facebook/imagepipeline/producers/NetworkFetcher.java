package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.network.NetworkResponseData;
import com.facebook.imagepipeline.producers.FetchState;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface NetworkFetcher<FETCH_STATE extends FetchState> {
    FETCH_STATE createFetchState(Consumer<EncodedImage> consumer, ProducerContext producerContext);

    void fetch(FETCH_STATE fetch_state, Callback callback);

    @Nullable
    Map<String, String> getExtraMap(FETCH_STATE fetch_state, int i);

    void onFetchCompletion(FETCH_STATE fetch_state, int i);

    boolean shouldPropagate(FETCH_STATE fetch_state);

    public interface Callback {
        void onCancellation();

        void onFailure(Throwable th);

        void onResponse(InputStream inputStream, int i) throws IOException;

        default void onResponse(NetworkResponseData data) throws IOException {
            if (data instanceof NetworkResponseData.Stream) {
                NetworkResponseData.Stream stream = (NetworkResponseData.Stream) data;
                onResponse(stream.getStream(), stream.getLength());
            } else {
                if (data instanceof NetworkResponseData.Bytes) {
                    NetworkResponseData.Bytes bytes = (NetworkResponseData.Bytes) data;
                    onResponse(new ByteArrayInputStream(bytes.getData(), 0, bytes.getLength()), bytes.getLength());
                    return;
                }
                throw new IllegalArgumentException("Unknown NetworkResponseData type: " + data.getClass());
            }
        }
    }
}
