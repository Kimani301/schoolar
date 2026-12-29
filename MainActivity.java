package com.scholarai.app;
import android.content.*;
import android.os.Bundle;
import android.net.Uri;
import android.print.PrintManager;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.core.content.FileProvider;
import com.getcapacitor.BridgeActivity;
import java.io.*;
public class MainActivity extends BridgeActivity {
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    WebView web = getBridge().getWebView();
    web.addJavascriptInterface(new Object() {
      @JavascriptInterface public void print() {
        runOnUiThread(() -> ((PrintManager) getSystemService(Context.PRINT_SERVICE))
          .print("Scholar AI", web.createPrintDocumentAdapter("Scholar AI"), null));
      }
      @JavascriptInterface public void share(String name, String mime, String data) {
        try {
          File file = new File(getCacheDir(), name.replaceAll("[^A-Za-z0-9._ -]", "_"));
          try (FileOutputStream out = new FileOutputStream(file)) { out.write(Base64.decode(data, Base64.DEFAULT)); }
          Uri uri = FileProvider.getUriForFile(MainActivity.this, getPackageName() + ".fileprovider", file);
          Intent send = new Intent(Intent.ACTION_SEND).setType(mime).putExtra(Intent.EXTRA_STREAM, uri)
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
          startActivity(Intent.createChooser(send, "Save or open with"));
        } catch (Exception e) { android.util.Log.e("ScholarAI", "share failed", e); }
      }
    }, "AndroidApp");
    web.reload();
  }
}
