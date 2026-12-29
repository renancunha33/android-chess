package app.xadrez;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.io.InputStream;
import java.util.Scanner;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.addJavascriptInterface(this, "Android");
        setContentView(web);
        try (InputStream in = getAssets().open("xadrez.html");
             Scanner s = new Scanner(in, "UTF-8").useDelimiter("\\A")) {
            web.loadDataWithBaseURL("https://xadrez.local/", s.next(), "text/html", "UTF-8", null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @JavascriptInterface
    public void sharePgn(String text) {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, text);
        startActivity(Intent.createChooser(i, "Exportar PGN"));
    }
}
