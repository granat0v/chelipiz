package net.minecraft.test;

import com.google.common.base.Stopwatch;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

public class XmlReportingTestCompletionListener implements TestCompletionListener {
	private Document document;
	private Element testSuiteElement;
	private Stopwatch stopwatch;
	private File file;
	public XmlReportingTestCompletionListener(File file) throws ParserConfigurationException { throw new UnsupportedOperationException(); }
	private Element addTestCase(GameTestState test, String name) { throw new UnsupportedOperationException(); }
	public void onTestFailed(GameTestState test) { throw new UnsupportedOperationException(); }
	public void onTestPassed(GameTestState test) { throw new UnsupportedOperationException(); }
	public void onStopped() { throw new UnsupportedOperationException(); }
	public void saveReport(File reportFile) throws TransformerException { throw new UnsupportedOperationException(); }
	public XmlReportingTestCompletionListener() {}
}
