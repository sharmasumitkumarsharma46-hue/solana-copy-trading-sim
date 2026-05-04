package com.starter.solana;

import org.apache.hc.client5.http.fluent.Request;

public class ZenrowsUrl {

    public static void main(final String... args) throws Exception {
        String apiUrl = "https://api.zenrows.com/v1/?apikey=ec26d39fca00c36e348413bcc91b19df1ec8b0b6&url=https%3A%2F%2Fwww.geckoterminal.com%2Fsolana%2Fpools%3Fsort%3D-pool_creation_date%26pool_creation_hours_ago%255Blte%255D%3D24%26liquidity%255Bgte%255D%3D20000%26pool_creation_hours_ago%255Bgte%255D%3D1%26tx_count_24h%255Bgte%255D%3D1000&js_render=true&js_instructions=%255B%257B%2522wait%2522%253A5000%257D%252C%257B%2522evaluate%2522%253A%2522window.scrollBy%280%252C%2520-replace-%29%2522%257D%252C%257B%2522wait%2522%253A5000%257D%255D";
        String replace = apiUrl.replace("-replace-", "3000");

        String response = Request.get(replace)
                .execute().returnContent().asString();

        System.out.println(response);
    }
}
