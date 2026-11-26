package io.github.expo.pika;

import kotlin.Metadata;

/* JADX INFO: compiled from: PPropertyAccessor.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H&J$\u0010\u0006\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0001H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lio/github/expo/pika/PPropertyAccessor;", "", "__pika$PropertyGet", "instance", "index", "", "__pika$PropertySet", "", "value", "pika-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PPropertyAccessor {
    Object __pika$PropertyGet(Object instance, int index);

    void __pika$PropertySet(Object instance, int index, Object value);
}
