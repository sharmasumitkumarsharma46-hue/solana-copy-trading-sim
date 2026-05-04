package com.starter.solana.service.scraperV2.zenrows;

import org.apache.hc.client5.http.fluent.Request;

import java.io.IOException;

public class ZenRowsService {
    public static String takeSourceCode(ZenRowsUrlBuilder zenRowsUrlBuilder) {
        try {
            String zenrowsEncodedUrl = zenRowsUrlBuilder.build();
            return Request.get(zenrowsEncodedUrl).execute().returnContent().asString();
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
