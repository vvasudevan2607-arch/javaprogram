package oops.abstraction;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebBrowser cb = new ChromeBrowser();
		cb.backward();
		cb.bookmark();
		cb.close();
		cb.forward();
		
		WebBrowser fb = new FirefoxBrowser();
		fb.launch();
		fb.maximize();
		fb.minimize();
		
		WebBrowser eb = new EdgeBrowser();
		eb.newtab();
		eb.refresh();
		eb.search();
	}

}
