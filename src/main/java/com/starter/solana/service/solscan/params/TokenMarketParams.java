package com.starter.solana.service.solscan.params;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenMarketParams {
    private List<String> token;
    private String sort_by;
    private List<String> program;
    private Integer page;
    private PageSize page_size;

    @Getter
    public enum PageSize {
        TEN(10),
        TWENTY(20),
        THIRTY(30),
        FORTY(40),
        SIXTY(60),
        HUNDRED(100);

        private final int value;

        PageSize(int value) {
            this.value = value;
        }
    }
}
