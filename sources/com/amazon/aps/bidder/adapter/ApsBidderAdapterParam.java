package com.amazon.aps.bidder.adapter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class ApsBidderAdapterParam {
    private final String accountId;

    private ApsBidderAdapterParam(Builder builder) {
        this.accountId = builder.accountId;
    }

    public static Builder builder() {
        return new Builder(0);
    }

    public String getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class Builder {
        private String accountId;

        public /* synthetic */ Builder(int i) {
            this();
        }

        public Builder accountId(String str) {
            this.accountId = str;
            return this;
        }

        public ApsBidderAdapterParam build() {
            return new ApsBidderAdapterParam(this, 0);
        }

        private Builder() {
        }
    }

    public /* synthetic */ ApsBidderAdapterParam(Builder builder, int i) {
        this(builder);
    }
}
