package main.java.com.app.collector.scraper;

import org.jsoup.nodes.Document;

public class VnExpressNewsScraper extends AbstractNewsScraper {

	@Override
	protected String extractTitle(Document doc) {
	    return doc.selectFirst("h1") != null
	            ? doc.selectFirst("h1").text()
	            : "";
	}

	@Override
	protected String extractContent(Document doc) {
	    return doc.select("article p").text();
	}

	@Override
	protected String extractTime(Document doc) {
		// VnExpress thường để ngày tháng trong span.date hoặc span.time-now hoặc meta tag
	    String time = doc.select("span.date").text();
	    if (time.isEmpty()) {
	        time = doc.select("span.time").text();
	    }
	    return time;
	}
}