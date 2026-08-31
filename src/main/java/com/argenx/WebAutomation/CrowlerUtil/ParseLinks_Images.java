package com.argenx.WebAutomation.CrowlerUtil;


import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import com.google.common.base.Strings;

/**
 * Returns the HREFs and SRCs from a JSOUP Document
 * Parses JavaScript used to load data into the Medicare state dropdown
 * @param htmlDocument JSoup document
 */
public class ParseLinks_Images {
	
	public ParseLinks_Images() {
		
	}
	
	public static List<String> getPageUrls(Document htmlDocument){
		
		List<String> pageUrls = new ArrayList<String>();
		
		Elements linksOnPage = parseLinks(htmlDocument);
		
		List<String> links = convertHrefToString(linksOnPage);
		
		List<String> medicaidStateUrls = getMedicaidStateUrls(htmlDocument);
		
		pageUrls.addAll(links);
		pageUrls.addAll(medicaidStateUrls);
		
		return pageUrls;
	}
	
	public static Elements parseLinks(Document htmlDocument) {
		
		Elements linksOnPage = htmlDocument.select("a[href]");
		
		return linksOnPage;
	}
	
	public static List<String> convertHrefToString(Elements linksOnPage) {
		
		List<String> links = new ArrayList<String>();
		
		for(Element link : linksOnPage) {
			
			links.add(link.attr("abs:href").replaceAll("(\\?.+)", ""));
		}		
		
		return links;
	}

	public static List<String> getImages(Document htmlDocument) {		
		
		List<String> imageSrcs = new ArrayList<String>();
		
		Elements elements = htmlDocument.select("img");
		
		for(Element link : elements) {
			
			if(!Strings.isNullOrEmpty(link.absUrl("src"))){

				imageSrcs.add(link.absUrl("src"));
			}
		}
		
		return imageSrcs;
	}
	//Get the medicare state URL dropdown data-options String
	public static List<String> getMedicaidStateUrls(Document htmlDocument) {
		
		List<String> medicaidUrls = new ArrayList<String>();
		String dataOptions = null;
		
		Element dropdownScript = htmlDocument.select("div.dropdown-component.inp-comp").first();
		
		try {
			
			dataOptions = dropdownScript.attr("data-options");
		}
		catch(java.lang.NullPointerException ex) {
			
		}
		
		if(!Strings.isNullOrEmpty(dataOptions)) {
			
			medicaidUrls = parseUrls(dataOptions);
		}
		
		return medicaidUrls;
	}
	//Parse the data-options String for the medicaid URLs
	public static List<String> parseUrls(String dataOptions) {
		
		List<String> urls = new ArrayList<String>();
		
		String regex = "((https?|ftp|gopher|telnet|file):((//)|(\\\\))+[\\w\\d:#@%/;$()~_?\\+-=\\.&]*)";
		
		Pattern pattern = Pattern.compile(regex);
		
		Matcher matcher = pattern.matcher(dataOptions);
		
		while(matcher.find()) {
			
			urls.add(matcher.group());
		}
		
		return urls;
	}
}
