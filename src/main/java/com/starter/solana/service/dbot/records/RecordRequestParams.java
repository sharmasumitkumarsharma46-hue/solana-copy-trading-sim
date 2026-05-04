package com.starter.solana.service.dbot.records;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RecordRequestParams {
        private String chain = "solana";
        private String type;
        private String myWallet;
        private String targetWallet;
        private String configId;

        public RecordRequestParams setChain(String chain) {
            this.chain = chain;
            return this;
        }

        public RecordRequestParams setType(String type) {
            this.type = type;
            return this;
        }

        public RecordRequestParams setMyWallet(String myWallet) {
            this.myWallet = myWallet;
            return this;
        }

        public RecordRequestParams setTargetWallet(String targetWallet) {
            this.targetWallet = targetWallet;
            return this;
        }

        public RecordRequestParams setConfigId(String configId) {
            this.configId = configId;
            return this;
        }
    }