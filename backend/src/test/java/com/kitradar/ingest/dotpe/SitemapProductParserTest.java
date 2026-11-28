package com.kitradar.ingest.dotpe;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SitemapProductParserTest {

    private final SitemapProductParser parser = new SitemapProductParser();

    @Test
    void readsPlainAndShowroomPrefixedProductRoutes() {
        String sitemap = """
                <urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9">
                  <url><loc>https://www.goalthread.in/product/1/One</loc></url>
                  <url><loc>https://showroom.dotpe.in/temporary-19131554949/product/33039143/Argentina-Home-25-26--FV-</loc></url>
                  <url><loc>https://www.goalthread.in/collections/all</loc></url>
                </urlset>
                """;

        assertThat(parser.parse(sitemap)).containsExactly(
                new SitemapProductParser.ProductLocation("1", "One"),
                new SitemapProductParser.ProductLocation("33039143", "Argentina-Home-25-26--FV-"));
    }
}
